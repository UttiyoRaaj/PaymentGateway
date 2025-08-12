Enhanced project notes:
- Default profile uses embedded H2 DB for quick dev. Use SPRING_PROFILES_ACTIVE=prod to run against Postgres defined in docker-compose.
- JWT secret in application.properties is for demo only. Use a secrets manager in prod.
- OutboxPublisher simulates publishing by logging. Replace with a real RabbitMQ publisher using Spring AMQP.
- Flyway migrations are included (V1__init_schema.sql).
