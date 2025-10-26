# ecommerce-backend

E-Commerce Backend Management - Spring Boot

## Tech
- Java 17, Spring Boot
- Maven
- Docker
- GitLab CI (example)

## Run locally
```bash
mvn spring-boot:run
# or build
mvn package
java -jar target/ecommerce-backend-0.0.1-SNAPSHOT.jar
```

## Docker
```bash
docker build -t ecommerce-backend:latest .
docker run -p 8080:8080 ecommerce-backend:latest
```

## Endpoints
- 
