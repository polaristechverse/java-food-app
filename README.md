# Food Ordering App (Spring Boot Demo)

## Run Locally
mvn spring-boot:run

Open:
http://localhost:8080/foods

## Build Jar
mvn clean package

## Docker Build
docker build -t foodapp .

## Run Docker
docker run -p 8080:8080 foodapp