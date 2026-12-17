# Assignment 6 — Spring Core, Spring Boot, and REST

Spring Boot 3.3.5 (Java 21) RESTful microservice for managing student records with layered architecture, Bean Validation (`@Valid`), centralized `@RestControllerAdvice` error handling, H2/JPA persistence, and OpenAPI 3 / Swagger UI documentation.

## Project Structure

```text
assignments/assignment6/
├── pom.xml
├── README.md
├── ARCHITECTURE.md
├── ENDPOINT_TEST_EVIDENCE.txt
├── openapi.json
└── src/
    ├── main/
    │   ├── java/com/hcl/assignment6/
    │   │   ├── Assignment6Application.java
    │   │   ├── config/
    │   │   │   ├── DataSeeder.java
    │   │   │   └── OpenApiConfig.java
    │   │   ├── controller/
    │   │   │   └── StudentController.java
    │   │   ├── dto/
    │   │   │   ├── ApiErrorResponse.java
    │   │   │   ├── StudentPatchRequest.java
    │   │   │   ├── StudentRequest.java
    │   │   │   └── StudentResponse.java
    │   │   ├── entity/
    │   │   │   └── Student.java
    │   │   ├── exception/
    │   │   │   ├── DuplicateResourceException.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── ResourceNotFoundException.java
    │   │   ├── repository/
    │   │   │   └── StudentRepository.java
    │   │   └── service/
    │   │       ├── StudentService.java
    │   │       └── StudentServiceImpl.java
    │   └── resources/
    │       └── application.yml
    └── test/
        └── java/com/hcl/assignment6/
            └── StudentControllerIntegrationTest.java
```

## REST API Endpoints

| Method | Path | Description | Status Codes |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/students` | List all students (optional `?department=`) | `200` |
| `GET` | `/api/v1/students/{id}` | Get student by ID | `200`, `404` |
| `POST` | `/api/v1/students` | Create a new student (`@Valid`) | `201`, `400`, `409` |
| `PUT` | `/api/v1/students/{id}` | Full update of a student (`@Valid`) | `200`, `400`, `404`, `409` |
| `PATCH` | `/api/v1/students/{id}` | Partial update of a student (`@Valid`) | `200`, `400`, `404`, `409` |
| `DELETE` | `/api/v1/students/{id}` | Delete a student | `204`, `404` |

## Build, Test, and Run

From `assignments/assignment6/`:

```powershell
# Run integration tests and package executable JAR
mvn clean package

# Start the Spring Boot service (default port 8080)
mvn spring-boot:run
# or:
java -jar target/student-rest-service-1.0.0.jar
```

Once running:
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`
- **H2 Console:** `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:studentsdb`, user: `sa`, blank password)

## Submission Artifacts
- [pom.xml](pom.xml) — Spring Boot 3.3.5 Maven configuration.
- [ARCHITECTURE.md](ARCHITECTURE.md) — Short architecture, validation, `@ControllerAdvice`, and OpenAPI explanation.
- [ENDPOINT_TEST_EVIDENCE.txt](ENDPOINT_TEST_EVIDENCE.txt) — Observed HTTP requests/responses across all endpoints and error paths.
- [openapi.json](openapi.json) — Exported OpenAPI 3.0.1 specification from `/v3/api-docs`.
