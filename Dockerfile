FROM maven:3.9.6-eclipse-temurin-17
WORKDIR /app
COPY target/spring-security-1-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 7070
ENTRYPOINT ["java","-jar","/app/app.jar"]
