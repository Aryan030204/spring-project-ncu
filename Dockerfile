FROM openjdk:8-jdk-alpine

VOLUME /tmp

COPY target/eventcraft-1.0.0.jar app.jar

EXPOSE 8080 8081 8761 8888

ENTRYPOINT ["java","-jar","/app.jar"]


