# Task Manager API

A production-grade RESTful API for managing tasks, built with **Java 21** and **Spring Boot 3**. It demonstrates a clean, layered architecture, input validation, standardized error handling, automated tests, interactive API documentation, containerization, and continuous integration.

[![CI](https://github.com/YOUR_USERNAME/task-manager-api/actions/workflows/ci.yml/badge.svg)](https://github.com/YOUR_USERNAME/task-manager-api/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen)
![License](https://img.shields.io/badge/License-MIT-blue)

> Replace `YOUR_USERNAME` in the badge URL above with your GitHub username after pushing.

## Features

- Full CRUD for tasks (`create`, `read`, `update`, `delete`)
- Filtering tasks by status (`TODO`, `IN_PROGRESS`, `DONE`)
- Bean Validation on request payloads with field-level error messages
- Centralized exception handling using RFC 7807 `ProblemDetail` responses
- Interactive API documentation via Swagger UI (OpenAPI 3)
- Health and info endpoints via Spring Boot Actuator
- In-memory H2 database with sample data seeded on startup
- Unit tests (Mockito) and integration tests (MockMvc)
- Multi-stage Docker build running as a non-root user
- GitHub Actions CI pipeline

## Tech Stack

| Concern            | Choice                              |
|--------------------|-------------------------------------|
| Language           | Java 21                             |
| Framework          | Spring Boot 3.3 (Web, Data JPA)     |
| Persistence        | Spring Data JPA + H2 (in-memory)    |
| Validation         | Jakarta Bean Validation             |
| API Docs           | springdoc-openapi (Swagger UI)      |
| Testing            | JUnit 5, Mockito, Spring MockMvc    |
| Build              | Maven                               |
| Containerization   | Docker (multi-stage)                |
| CI                 | GitHub Actions                      |

## Architecture

The project follows a conventional layered architecture, keeping responsibilities cleanly separated:

```
controller  ->  service  ->  repository  ->  database
   (web)       (business)     (data access)    (H2)
```

- **controller** – HTTP endpoints, request/response mapping
- **service** – business logic, transactions
- **repository** – Spring Data JPA persistence
- **domain** – JPA entities and enums
- **dto** – immutable request/response records
- **exception** – custom exceptions and the global handler
- **config** – OpenAPI metadata and sample data seeding

## Getting Started

### Prerequisites

- JDK 21+
- Maven 3.9+ (or use the bundled Maven if your IDE provides one)

### Run locally

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

### Run the tests

```bash
mvn clean verify
```

### Build a runnable JAR

```bash
mvn clean package
java -jar target/task-manager-api-1.0.0.jar
```

### Run with Docker

```bash
docker build -t task-manager-api .
docker run -p 8080:8080 task-manager-api
```

## API Documentation

Once running, explore the API interactively:

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI spec: http://localhost:8080/v3/api-docs
- H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:taskdb`, user: `sa`)

## API Reference

Base path: `/api/v1/tasks`

| Method | Path                    | Description                  | Success |
|--------|-------------------------|------------------------------|---------|
| GET    | `/api/v1/tasks`         | List tasks (optional `?status=`) | 200 |
| GET    | `/api/v1/tasks/{id}`    | Get a task by id             | 200     |
| POST   | `/api/v1/tasks`         | Create a task                | 201     |
| PUT    | `/api/v1/tasks/{id}`    | Update a task                | 200     |
| DELETE | `/api/v1/tasks/{id}`    | Delete a task                | 204     |

### Example: create a task

```bash
curl -X POST http://localhost:8080/api/v1/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Prepare demo","description":"Walk through the API","status":"TODO"}'
```

```json
{
  "id": 4,
  "title": "Prepare demo",
  "description": "Walk through the API",
  "status": "TODO",
  "createdAt": "2026-05-31T12:00:00Z",
  "updatedAt": "2026-05-31T12:00:00Z"
}
```

### Example: validation error response (RFC 7807)

```json
{
  "type": "about:blank",
  "title": "Validation Failed",
  "status": 400,
  "detail": "One or more fields are invalid",
  "errors": {
    "title": "title must not be blank"
  }
}
```

The `requests.http` file in the project root contains ready-to-run requests for use with IDE HTTP clients.

## Project Structure

```
task-manager-api/
├── src/
│   ├── main/
│   │   ├── java/com/portfolio/taskmanager/
│   │   │   ├── TaskManagerApplication.java
│   │   │   ├── config/        # OpenAPI + data seeding
│   │   │   ├── controller/    # REST endpoints
│   │   │   ├── domain/        # JPA entities + enums
│   │   │   ├── dto/           # request/response records
│   │   │   ├── exception/     # custom exceptions + handler
│   │   │   ├── repository/    # Spring Data repositories
│   │   │   └── service/       # business logic
│   │   └── resources/
│   │       └── application.yml
│   └── test/                  # unit + integration tests
├── .github/workflows/ci.yml   # CI pipeline
├── Dockerfile
├── requests.http
└── pom.xml
```

## License

Released under the [MIT License](LICENSE).
