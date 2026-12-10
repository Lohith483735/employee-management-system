# EmployeeHub

A Java Spring Boot employee directory with a responsive dashboard, authenticated REST API, employee CRUD, department summaries and database persistence.

## Stack
Java 17, Spring Boot 3.5.8, Spring MVC, Spring Data JPA, Spring Security, Bean Validation, H2, MySQL, Maven, HTML/CSS/JavaScript.

## Run locally
Install Java 17+ and Maven. Set environment variables EMPLOYEEHUB_USER and EMPLOYEEHUB_PASSWORD to your chosen credentials (password at least 12 characters). For example in PowerShell:

```powershell
$env:EMPLOYEEHUB_USER="admin"
$env:EMPLOYEEHUB_PASSWORD="replace-with-your-own-password"
mvn spring-boot:run
```

Open http://localhost:8080 and sign in. The default H2 database persists in ./data. No MySQL installation is needed for the default mode.

## MySQL mode
Create a database named employeehub, then set SPRING_PROFILES_ACTIVE=mysql, DB_URL=jdbc:mysql://localhost:3306/employeehub, DB_USER and DB_PASSWORD to your local database credentials. Run the same Maven command.

## API
All routes require authentication. Writes also require a CSRF token (the dashboard handles this).
- GET /api/employees — list employees
- POST /api/employees — create
- PUT /api/employees/{id} — update
- DELETE /api/employees/{id} — delete

Employee fields: name, email, department, title.

## Tests
Run `mvn test`. Integration tests cover authentication, CSRF, validation and CRUD. Tests and live startup have not yet been executed in the publishing environment.

## Scope
This is a local portfolio prototype with one administrator role. Attendance, multiple roles, production deployment, database migrations and password management are future enhancements. Use fictional employee records only. Do not expose this prototype publicly without further security review.

## Author
[Lohith](https://github.com/Lohith483735)
