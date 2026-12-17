# Assignment 6 — Architecture & Design Explanation

## 1. Layered Architecture & Spring Core IoC

The service follows a clean five-layer Spring Boot architecture wired via **constructor-based Dependency Injection** (Spring Core IoC):

```mermaid
flowchart LR
    Client["HTTP Client / Swagger UI"] --> Controller["StudentController (@RestController + @Valid)"]
    Controller --> Service["StudentServiceImpl (@Service + @Transactional)"]
    Service --> Repo["StudentRepository (JpaRepository)"]
    Repo --> DB[("H2 In-Memory DB")]
    Controller -. "exceptions" .-> Advice["GlobalExceptionHandler (@RestControllerAdvice)"]
    Advice --> Client
```

### Separation of Responsibilities
1. **Controller (`controller/StudentController.java`)**:
   Handles HTTP routing (`/api/v1/students`), request deserialization, Bean Validation (`@Valid`), status codes (`200`, `201`, `204`), `Location` header construction, and OpenAPI annotations. Contains zero business or persistence logic.
2. **DTO (`dto/`)**:
   Decouples external JSON contracts from the JPA database model:
   - `StudentRequest` (`POST` / `PUT` full payload with `@NotBlank`, `@Pattern`, `@Email`, `@Min`/`@Max`, `@DecimalMin`/`@DecimalMax`)
   - `StudentPatchRequest` (`PATCH` partial payload where null fields remain unchanged and non-null fields are validated)
   - `StudentResponse` (includes computed letter `grade`)
   - `ApiErrorResponse` (consistent error payload for all error responses)
3. **Service (`service/StudentService.java`, `StudentServiceImpl.java`)**:
   Owns business logic, transaction boundaries (`@Transactional`), input normalization, uniqueness checks (`rollCode` and `email`), Entity-DTO mapping, and grade calculation via a Java 21 `switch` expression.
4. **Repository (`repository/StudentRepository.java`)**:
   Extends `JpaRepository<Student, Long>` with derived query methods (`findByDepartmentIgnoreCase`, `existsByRollCodeIgnoreCase`, `existsByEmailIgnoreCaseAndIdNot`).
5. **Entity (`entity/Student.java`)**:
   Maps the `students` relational table with JPA constraints (`unique = true`, `nullable = false`, precision/scale). Never exposed directly in REST responses.

---

## 2. REST Operations, Validation & Error Handling

- **HTTP Verbs:** `GET` (list / department filter / by ID), `POST` (`201 Created` + `Location`), `PUT` (full replacement), `PATCH` (partial update of only non-null fields), and `DELETE` (`204 No Content`).
- **Bean Validation (`@Valid`):** Invalid inputs fail before entering the service layer, triggering `MethodArgumentNotValidException`.
- **Centralized Error Handling (`@RestControllerAdvice`):** `GlobalExceptionHandler` intercepts `MethodArgumentNotValidException` (`400` with `fieldErrors` map), `HttpMessageNotReadableException` / `MethodArgumentTypeMismatchException` (`400`), `ResourceNotFoundException` (`404`), and `DuplicateResourceException` (`409 Conflict`).

---

## 3. OpenAPI 3 Documentation
Configured via `springdoc-openapi-starter-webmvc-ui` (`2.6.0`) and `OpenApiConfig.java`:
- OpenAPI 3.0.1 specification: `GET /v3/api-docs` (exported to [openapi.json](openapi.json))
- Interactive Swagger UI: `GET /swagger-ui.html`
