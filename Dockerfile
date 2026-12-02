FROM maven:3.9.9-eclipse-temurin-21

RUN apt-get update \
    && apt-get install -y --no-install-recommends \
        curl \
        libasound2t64 \
        libgl1 \
        libgtk-3-0t64 \
        libxext6 \
        libxrender1 \
        libxtst6 \
        novnc \
        websockify \
        x11vnc \
        xvfb \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY pom.xml .
COPY src ./src
RUN mvn -B package
RUN mvn -B org.apache.maven.plugins:maven-dependency-plugin:3.6.1:go-offline

COPY docker/app-entrypoint.sh /usr/local/bin/app-entrypoint.sh
RUN sed -i 's/\r$//' /usr/local/bin/app-entrypoint.sh \
    && chmod +x /usr/local/bin/app-entrypoint.sh

ENV DB_HOST=mysql \
    DB_PORT=3306 \
    DB_NAME=mydatabase \
    DB_USER=vacationapp

EXPOSE 6080

HEALTHCHECK --interval=10s --timeout=5s --start-period=60s --retries=6 \
    CMD curl --fail --silent http://127.0.0.1:6080/vnc.html > /dev/null || exit 1

ENTRYPOINT ["/usr/local/bin/app-entrypoint.sh"]
