# EventHub — Spring Boot Lab 1

A starter REST API built in a CPRG 220 lab at SAIT. It introduces the basics of a Spring Boot web application.

## What it covers
- A layered structure: controller → service → model, with a DTO
- REST endpoints for events and a health-check endpoint
- **Spring Profiles**: separate `dev`, `test` and `prod` configurations (ports 8080 / 8081 / 8082)
- Bean Validation

## Tech
Java 17 · Spring Boot 3 · Maven

## Run
```bash
./mvnw spring-boot:run                                  # dev profile (default)
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod  # prod profile
```

The full version of this project, with authentication, a database and registrations, is in [EventHub-Assign1](https://github.com/Xavier030/EventHub-Assign1).
