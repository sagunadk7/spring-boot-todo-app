# Spring Boot To-Do App

A Java/Spring Boot CRUD application for managing personal tasks, with user registration, login, and JWT-based authentication. Tasks support descriptions, priorities, statuses, completion tracking, and timestamps.

## Features

- Register and log in users
- JWT authentication for protected API routes
- Create, list, retrieve, update, and delete tasks
- Task priorities: `HIGH`, `MEDIUM`, `LOW`
- Task statuses: `TODO`, `IN_PROGRESS`, `COMPLETED`
- Paginated task listing, with sorting by supported fields
- PostgreSQL persistence through Spring Data JPA

## Technology stack

- Java 21
- Spring Boot 4.1.0
- Spring Web MVC, Spring Security, Spring Data JPA
- PostgreSQL
- Maven Wrapper
- JJWT 0.12.6 and Lombok

## Prerequisites

- JDK 21
- PostgreSQL

A Maven Wrapper is included, so a separate Maven installation is not required.

## Getting started

1. Clone the repository:

   ```bash
   git clone https://github.com/sagunadk7/spring-boot-todo-app.git
   cd spring-boot-todo-app
   ```

2. Create a PostgreSQL database. The current datasource configuration uses `mytodoapp` on `localhost:5432`.

3. Configure the database connection in `src/main/resources/application.properties` (or replace the current values with environment-specific configuration):

   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/mytodoapp
   spring.datasource.username=your_database_user
   spring.datasource.password=your_database_password
   ```

4. Start the application:

   ```bash
   # macOS / Linux
   ./mvnw spring-boot:run

   # Windows
   mvnw.cmd spring-boot:run
   ```

   The default Spring Boot port is `8080`.

## Authentication

Register and log in through the public authentication endpoints. Login returns a JWT. Include it when calling protected endpoints:

```http
Authorization: Bearer <your-jwt>
```

The current security configuration permits `/api/v1/auth/register`, `/api/v1/auth/login`, and `/api/v1/auth/check`; other routes require authentication. CORS is currently configured for `http://127.0.0.1:5500`.

> **Security warning:** The repository currently defines a JWT signing secret in source code and database credentials in `application.properties`. Replace these with secure external configuration before deployment, and rotate any credentials that have been shared. Never commit production secrets.

## API overview

Base path: `/api/v1`

### Authentication

| Method | Path | Purpose | Access |
| --- | --- | --- | --- |
| `POST` | `/api/v1/auth/register` | Register a user | Public |
| `POST` | `/api/v1/auth/login` | Authenticate and receive a JWT | Public |
| `POST` | `/api/v1/auth/change-password` | Change a password | Authenticated |
| `GET` | `/api/v1/auth/check` | Check route (currently throws an exception) | Public |

### Tasks

| Method | Path | Purpose | Access |
| --- | --- | --- | --- |
| `GET` | `/api/v1/tasks/user` | List the authenticated user's tasks; supports Spring `Pageable` query parameters | Authenticated |
| `GET` | `/api/v1/tasks/user/{taskId}` | Retrieve a task by ID | Authenticated |
| `POST` | `/api/v1/tasks/user` | Create a task | Authenticated |
| `PATCH` | `/api/v1/tasks/user` | Update a task | Authenticated |
| `DELETE` | `/api/v1/tasks/user/{taskId}` | Delete a task | Authenticated |

A task creation request has this shape:

```json
{
  "title": "Plan the week",
  "description": "Write down key priorities",
  "priority": "MEDIUM"
}
```

The update request uses the `TaskUpdateDto` fields: `TaskId`, `title`, `status`, `completed`, `priority`, `description`, and `updatedAt`. Enum values are case-sensitive.

## Build and tests

```bash
./mvnw test
./mvnw package
```

On Windows, use `mvnw.cmd` instead of `./mvnw`.

## Project structure

```text
src/main/java/com/sagun/todoapp/
├── config/       # Spring Security and CORS configuration
├── controller/   # Authentication and task REST endpoints
├── dto/          # API request and response objects
├── entity/       # User and task JPA entities
├── enums/        # Task priority and status values
├── filter/       # JWT request filter
├── repository/   # Spring Data repositories
├── service/      # User and task business logic
└── utils/        # JWT and password utilities
src/test/         # Tests
```

## Notes

The project currently uses Hibernate `ddl-auto=update`; review database and schema-management settings before production use. No license is specified in the repository.
