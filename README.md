
# Homework 3 - Book Management API

A simple RESTful Web API built with Java 17 and Spring Boot.

The project demonstrates Layered Architecture, Continuous Integration (CI), and Docker.

## Technologies Used

- Java 17
- Spring Boot
- Maven
- GitHub Actions
- Docker
- Docker Compose

## Project Architecture

The application follows a three-layer architecture:

1. **Presentation Layer:** BookController handles HTTP requests.
2. **Business Logic Layer:** BookService handles business rules and validation.
3. **Data Layer:** BookRepository provides data access using an in-memory List.

Dependency Injection is used to connect the layers.

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/books | Get all books |
| POST | /api/books | Add a new book |
| DELETE | /api/books/{id} | Delete a book |

## Error Handling

- HTTP 400: Returned when the book title or author is empty.
- HTTP 404: Returned when the requested book does not exist.

## Run Locally

Make sure Java 17 and Maven are installed.

Run the application using:

```bash
mvn spring-boot:run
```

The API will be available at:

http://localhost:8080/api/books

## Run with Docker

Make sure Docker Desktop is installed and running.

Build and start the application:

```bash
docker compose up --build
```

The API will be available at:

http://localhost:8080/api/books

## Continuous Integration

GitHub Actions automatically builds the project using Maven whenever changes are pushed to the repository.

## Data Storage

Books are stored in an in-memory List. Data is not persisted after application restart.
