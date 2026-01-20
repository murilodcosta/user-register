# User Register (Training Project)

This is a simple training/study project to practice Spring Boot, Lombok, H2 and basic Java concepts. It is not intended for production use.

## What the project does
- Demonstrates a basic REST API for managing users (CRUD).
- Uses Spring Boot for application framework, Spring Data JPA for persistence.
- Uses Lombok to reduce boilerplate on entities.
- Uses H2 in-memory database for quick local development.
- Provides simple validation and error handling (project-dependent; check sources).

## Requirements
- Java 23.0.2+
- Maven 3.9.9+

## How to run
- From command line:
  - mvn clean package
  - mvn spring-boot:run
  - or: java -jar target/your-artifact-name.jar
- From IDE: run the main Spring Boot application class.

## Example API usage

- Create a user:
  curl -X POST -H "Content-Type: application/json" -d '{"name":"Murilo","email":"murilo@example.com"}' http://localhost:8080/users

- Get all users:
  curl http://localhost:8080/users

- Get a user by id:
  curl http://localhost:8080/users/{id}

- Update a user:
  curl -X PUT -H "Content-Type: application/json" -d '{"name":"Murilo Updated"}' http://localhost:8080/users/{id}

- Delete a user:
  curl -X DELETE http://localhost:8080/users/{id}

## Notes
- This repository is for learning purposes. Review and adapt patterns (security, validations, exception handling) before using in production.
- Endpoints, entity fields and exact configs may vary - check project source files for exact names and paths.

## License & Contribution
- No special license included. Feel free to experiment and modify for personal learning.
- Contributions are optional; keep changes simple and focused on learning.

