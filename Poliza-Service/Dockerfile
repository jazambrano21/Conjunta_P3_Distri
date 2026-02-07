FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY build.gradle settings.gradle ./
COPY src ./src

RUN gradle build -x test --no-daemon

EXPOSE 8087

ENTRYPOINT ["java", "-jar", "build/libs/*.jar"]
