# ☕ Java Order Processing Service

A Spring Boot backend for order intake and workflow status management.

## What this demonstrates

- Java 17 records and typed domain models
- Spring Boot REST controllers
- Jakarta-style validation-ready request design
- Order workflow filtering and status updates
- Centralized API exception handling
- Spring Actuator monitoring
- JUnit 5 testing
- Maven project structure

## API

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/orders` | List orders |
| GET | `/api/orders?status=RECEIVED` | Filter |
| POST | `/api/orders` | Create order |
| PATCH | `/api/orders/{id}/status?value=PROCESSING` | Update workflow |
| GET | `/actuator/health` | Health |

## Run

Requirements: **Java 17+** and **Maven 3.9+**.

```bash
mvn spring-boot:run
mvn test
```

## Recruiter scan

**Java 17 · Spring Boot · REST API · Validation · JUnit 5 · Actuator · HTTP · Backend Development · API Design · Maven**

## Author

**Aditya Yadav — Software Development / Full-Stack Engineering**

- LinkedIn: https://www.linkedin.com/in/aditya-yadav-tech
- Email: ydaditya39@gmail.com

## Extension path

PostgreSQL, Spring Data JPA, Kafka events, authentication, idempotency and Docker.
