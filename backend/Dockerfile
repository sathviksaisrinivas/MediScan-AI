FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY target/mediscan-backend-0.1.0.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]