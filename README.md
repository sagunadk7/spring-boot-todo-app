# Spring Boot To-Do App

A RESTful task-management backend built with Java and Spring Boot. It supports user registration and login, JWT authentication, and CRUD operations for tasks owned by the authenticated user.

## Features

- User registration and credential validation
- JWT-protected API routes
- Task creation, retrieval, update, deletion, and pagination
- Task priorities (`HIGH`, `MEDIUM`, `LOW`)
- Task statuses (`TODO`, `IN_PROGRESS`, `COMPLETED`)
- BCrypt password encoding
- PostgreSQL persistence with Spring Data JPA

## Tech Stack

- Java 21
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Security
- Spring Data JPA
- PostgreSQL
- JJWT 0.12.6
- Lombok
- Maven Wrapper

## Prerequisites

- JDK 21
- PostgreSQL
- Git

Maven is optional because the Maven Wrapper is included.

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/sagunadk7/spring-boot-todo-app.git
   cd spring-boot-todo-app
   ```

2. Create a PostgreSQL database named `mytodoapp`.

3. Update `src/main/resources/application.properties` with your PostgreSQL credentials:

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/mytodoapp
   spring.datasource.username=your_database_user
   spring.datasource.password=your_database_password
   ```

4. Run the application:

   ```bash
   ./mvnw spring-boot:run
   ```

   Windows:

   ```powershell
   mvnw.cmd spring-boot:run
   ```

The API is available at `http://localhost:8080` by default.

## API Usage

### Register

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "demo",
    "email": "demo@example.com",
    "password": "StrongPassword1!"
  }'
```

### Login

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "demo",
    "email": "demo@example.com",
    "password": "StrongPassword1!"
  }'
```

The login response contains a JWT:

```json
{
  "name": "demo",
  "email": "demo@example.com",
  "token": "<jwt>"
}
```

Send the token as a bearer token for protected endpoints:

```http
Authorization: Bearer <jwt>
```

### Create a Task

```bash
curl -X POST http://localhost:8080/api/v1/tasks/user \
  -H "Authorization: Bearer <jwt>" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Plan the week",
    "description": "Write down key priorities",
    "priority": "MEDIUM"
  }'
```

## API Overview

Base path: `/api/v1`

### Authentication

| Method | Endpoint | Purpose | Access |
| --- | --- | --- | --- |
| `POST` | `/auth/register` | Register a user | Public |
| `POST` | `/auth/login` | Authenticate and receive a JWT | Public |
| `POST` | `/auth/change-password` | Change a password | Authenticated |
| `GET` | `/auth/check` | Test route; currently throws an exception | Public |

### Tasks

| Method | Endpoint | Purpose | Access |
| --- | --- | --- | --- |
| `GET` | `/tasks/user` | List tasks with Spring `Pageable` parameters | Authenticated |
| `GET` | `/tasks/user/{taskId}` | Retrieve a task by ID | Authenticated |
| `POST` | `/tasks/user` | Create a task | Authenticated |
| `PATCH` | `/tasks/user` | Update a task | Authenticated |
| `DELETE` | `/tasks/user/{taskId}` | Delete a task | Authenticated |

Paginated requests can use parameters such as `page=0`, `size=10`, and `sort=createdAt,desc`.

Enum values are case-sensitive: use `HIGH`, `MEDIUM`, or `LOW` for priority and `TODO`, `IN_PROGRESS`, or `COMPLETED` for status.

## Build and Test

```bash
./mvnw test
./mvnw package
```

On Windows, use `mvnw.cmd` instead of `./mvnw`.

## Project Structure

```text
src/main/java/com/sagun/todoapp/
├── config/       # Security and CORS configuration
├── controller/   # REST controllers
├── dto/          # Request and response records
├── entity/       # JPA entities
├── enums/        # Task priority and status enums
├── exceptions/   # Exception handling
├── filter/       # JWT request filter
├── repository/   # Spring Data repositories
├── service/      # Application services
└── utils/        # JWT and password utilities
```

## Configuration Notes

- Hibernate DDL mode is set to `update`. Review this setting before deploying to a production database.
- CORS currently allows only `http://127.0.0.1:5500`.
- JWTs expire after one hour.

> **Security warning:** The current source contains a hard-coded JWT signing key and `application.properties` contains database credentials. Move all secrets to environment-specific configuration before deployment and rotate credentials that are already exposed.

## License

No license is currently specified.
