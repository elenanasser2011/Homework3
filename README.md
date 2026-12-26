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

1. **Presentation Layer:** BookController handles HTTP requests and communicates only with the BookService interface.
2. **Business Logic Layer:** BookService defines the service interface, while BookServiceImpl implements business rules and input validation.
3. **Data Layer:** BookRepository defines the data access interface, while InMemoryBookRepository implements data storage using an in-memory List.

Constructor-based Dependency Injection is used to connect the layers through interfaces.

## API Endpoints

| Method | Endpoint | Description | Success Response |
|--------|----------|-------------|------------------|
| GET | /api/books | Get all books | 200 OK |
| POST | /api/books | Add a new book | 201 Created |
| DELETE | /api/books/{id} | Delete a book by ID | 204 No Content |

### Example JSON Request (POST)

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "publishedYear": 2008
}
```

## Error Handling

The API handles invalid requests with appropriate HTTP status codes:

- **HTTP 400 Bad Request:** Returned when the book title or author is empty or invalid.
- **HTTP 404 Not Found:** Returned when the requested book does not exist.

Error responses include a JSON message explaining the problem.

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

Build and start the application using:

```bash
docker compose up --build
```

The API will be available at:

http://localhost:8080/api/books

To stop the application, press `Ctrl + C` in the terminal running Docker Compose.

## Continuous Integration

GitHub Actions automatically builds the project using Maven whenever changes are pushed to the repository.

The workflow is configured in:

`.github/workflows/maven.yml`

## Data Storage

Books are stored in an in-memory List using the repository implementation.

Data is not persisted after application restart.

## GitHub Repository

[Homework 3 - Book Management API](https://github.com/elenanasser2011/Homework3)

## Team

| Full Name | Student ID | GitHub Username |
|---|---|---|
| عبدالله عرفان عكاشة | 1720073401 | abdakashah@gmail.com |
| ايلينا زهير ناصر | 1721145070 |(https://github.com/elenanasser2011) |
| ميرا رياض ركاب | 1722204153 | rkmira077@gmail.com |
| رند انور الحرفوش | 1720041639 | randalharfoush@gmail.com |
| اسامة عماد الهبو | 1720041881 | osama-habo@gmail.com |