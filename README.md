# spring-microservices-jdk17

Production-grade Spring Boot microservices starter (JDK 17)

Services
- auth-service: JWT auth example (demo/stub)
- order-service: CRUD with PostgreSQL (JPA + Testcontainers for CI)

Quick start (local)
1. Install JDK 17, Maven, Docker & Docker Compose.
2. Build & run services:
   mvn -pl . -am clean package
   docker-compose up --build
3. Order service endpoints:
   GET  http://localhost:8081/api/v1/orders
   POST http://localhost:8081/api/v1/orders  (JSON body)
4. Auth service:
   POST http://localhost:8082/api/v1/auth/login
