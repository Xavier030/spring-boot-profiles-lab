# EventHub — Event Management API

A REST API for an event management platform, built with **Java 17** and **Spring Boot 3**. Users can browse and search events, register for them and manage their accounts. Administrators manage the event catalogue.

Built as Assignment 1 for **CPRG 220** at the Southern Alberta Institute of Technology (SAIT).

---

## Features

- **Authentication and authorization**: user registration and login with **JWT** tokens, password hashing, and role-based access with **Spring Security**. Only admins can create or delete events.
- **Password reset**: users request a reset token by email, then set a new password.
- **Events**: list all events or one by ID; filter by category, price or active status; search by keyword.
- **Registrations**: users register for events, view their registrations and cancel them.
- **Database migrations**: the schema and seed data are versioned with **Flyway** (`V1__init.sql`, `V2__seed.sql`).
- **Validation**: request bodies use DTOs with Bean Validation.
- **AI and FAQ endpoints (prototype)**: endpoints for chat, event descriptions, tags and FAQ answers. They currently return mock responses; the Gemini integration is a placeholder.

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 (Web, Security, Data JPA, Validation) |
| Database | MySQL with Flyway migrations |
| Auth | Spring Security + JWT (jjwt) |
| Build | Maven (wrapper included) |
| Other | Lombok |
| API testing | Postman |

## Project Structure

```
src/main/java/com/eventhub
├── config/        # Security, CORS and password encoder configuration
├── controller/    # REST controllers (auth, events, registrations, users, AI, FAQ)
├── dto/           # Request and response objects
├── entity/        # JPA entities: User, Role, Event, Category, Registration, ...
├── repository/    # Spring Data JPA repositories
├── security/      # JWT authentication filter
└── service/       # Business logic (and impl/)
src/main/resources
├── application.properties
└── db/migration/  # Flyway scripts
```

## Database

Eight tables: `users`, `roles`, `user_roles`, `events`, `categories`, `registrations`, `registration_items` and `password_reset_tokens`. Flyway creates them and loads sample data on first start-up.

## Getting Started

### Prerequisites
- Java 17+
- MySQL 8 running locally

### 1. Create the database
```sql
CREATE DATABASE eventhub;
```

### 2. Configure credentials
Keep real credentials out of Git. Spring Boot reads environment variables, so set them before you run the app:

```bash
export SPRING_DATASOURCE_USERNAME=root
export SPRING_DATASOURCE_PASSWORD=your_mysql_password
```

### 3. Run
```bash
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```
The API runs at `http://localhost:8080`.

## API Endpoints

### Auth — `/api/auth` (public)
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Create an account |
| POST | `/api/auth/login` | Log in and receive a JWT |
| POST | `/api/auth/request-reset` | Request a password reset token |
| POST | `/api/auth/reset-password` | Set a new password with the token |

### Events — `/api/events`
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/events` | List all events |
| GET | `/api/events/{id}` | Get one event |
| GET | `/api/events/category/{categoryId}` | Events in a category |
| GET | `/api/events/price` | Filter events by price |
| GET | `/api/events/active` | Active events only |
| GET | `/api/events/search` | Search events by keyword |
| POST | `/api/events` | Create an event (**ADMIN**) |
| DELETE | `/api/events/{id}` | Delete an event (**ADMIN**) |

### Registrations — `/api/registrations`
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/registrations` | Register for an event |
| GET | `/api/registrations` | List registrations |
| GET | `/api/registrations/user/{userId}` | A user's registrations |
| DELETE | `/api/registrations/{id}` | Cancel a registration |

### Users — `/api/users`
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/users` | List users |
| GET | `/api/users/{id}` | Get one user |

### AI and FAQ (prototype, mock responses) — `/api/ai`, `/api/faq`
`/api/ai/chat`, `/api/ai/event/description`, `/api/ai/event/tags`, `/api/ai/event/structured`, `/api/ai/event/schedule`, `/api/faq/search`, `/api/faq/rag`

### Authentication header
Protected endpoints need the token from `/api/auth/login`:
```
Authorization: Bearer <your-jwt-token>
```

## Testing

I tested every endpoint with a Postman collection: register → log in → use the JWT on protected routes → admin-only routes with an admin account.

## Future Improvements

- Connect the AI endpoints to the real Gemini API
- Add Swagger / OpenAPI documentation (springdoc)
- Add unit and integration tests for the services and controllers
- Deploy with Docker

## Author

**Sherry** — [LinkedIn](https://www.linkedin.com/in/sherry030/) · [GitHub](https://github.com/Xavier030) · [Portfolio](https://aboutme-n06j.onrender.com)
