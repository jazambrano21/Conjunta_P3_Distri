FROM openjdk:17-jdk-slim

WORKDIR /app

COPY build.gradle settings.gradle ./
COPY src ./src

RUN gradle build -x test --no-daemon

EXPOSE 8088

ENTRYPOINT ["java", "-jar", "build/libs/*.jar"]
