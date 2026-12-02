#!/bin/sh
set -eu

Xvfb :99 -screen 0 1280x800x24 -ac -nolisten tcp &
export DISPLAY=:99

x11vnc -display "$DISPLAY" -forever -shared -nopw -localhost -rfbport 5900 &
websockify --web=/usr/share/novnc 6080 127.0.0.1:5900 &

exec mvn -B -o org.openjfx:javafx-maven-plugin:0.0.8:run
