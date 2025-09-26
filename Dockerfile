FROM ubuntu:latest
FROM openjdk:21-jdk-slim
LABEL authors="aleksavelickovic"

WORKDIR /app

COPY /classes/artifacts/sr44_2023_uop_jar/sr44-2023-uop.jar /app
COPY /classes/artifacts/sr44_2023_uop_jar/jcalendar-1.4.jar /app
COPY /classes/artifacts/sr44_2023_uop_jar/miglayout15-swing.jar /app
COPY /data /app/data

RUN apt-get update && apt-get install -y \
    libxext6 \
    libxrender1 \
    libxi6 \
    libxtst6 \
    libgtk-3-0 \
    && apt-get clean && rm -rf /var/lib/apt/lists/*


ENTRYPOINT ["java", "-jar", "sr44-2023-uop.jar"]