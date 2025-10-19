FROM openjdk:21-jdk
LABEL maintainer="example.com"
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]