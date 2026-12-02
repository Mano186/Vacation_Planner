#!/bin/sh
set -eu

Xvfb :99 -screen 0 1280x800x24 -ac -nolisten tcp &
export DISPLAY=:99

attempt=0
while [ ! -S /tmp/.X11-unix/X99 ]; do
    if ! kill -0 "$!" 2>/dev/null; then
        echo "Xvfb exited before its display became ready." >&2
        exit 1
    fi
    attempt=$((attempt + 1))
    if [ "$attempt" -ge 50 ]; then
        echo "Timed out waiting for the Xvfb display." >&2
        exit 1
    fi
    sleep 0.2
done

x11vnc -display "$DISPLAY" -forever -shared -nopw -localhost -rfbport 5900 \
    -o /tmp/x11vnc.log &
VNC_PID=$!

attempt=0
while ! grep -q "Listening for VNC connections on TCP port 5900" /tmp/x11vnc.log 2>/dev/null; do
    if ! kill -0 "$VNC_PID" 2>/dev/null; then
        cat /tmp/x11vnc.log >&2
        echo "The VNC server exited before becoming ready." >&2
        exit 1
    fi
    attempt=$((attempt + 1))
    if [ "$attempt" -ge 50 ]; then
        cat /tmp/x11vnc.log >&2
        echo "Timed out waiting for the VNC server." >&2
        exit 1
    fi
    sleep 0.2
done

websockify --web=/usr/share/novnc 6080 127.0.0.1:5900 &
exec mvn -B -o org.openjfx:javafx-maven-plugin:0.0.8:run
