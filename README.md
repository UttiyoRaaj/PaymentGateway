# Scalable Payment System (Enhanced)

Enhanced interview-grade Spring Boot microservice demonstrating:
- Payment creation with idempotency
- Outbox pattern with scheduled publisher (mocking RabbitMQ)
- Swagger/OpenAPI (springdoc)
- JWT-based security (simple HS256 implementation)
- Flyway DB migrations
- Docker Compose (Postgres + RabbitMQ)
- Exception handling and structured logging

## How to run (dev)
- Build: mvn package
- Run: java -jar target/payment-service-0.0.1-SNAPSHOT.jar (uses H2 by default)

## How to run with Docker Compose (prod-like)
- docker-compose up --build
- App will connect to Postgres and RabbitMQ defined in docker-compose.yml
