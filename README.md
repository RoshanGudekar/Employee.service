# Employee Management REST API

A simple CRUD REST API built with **Spring Boot**, **Spring Data JPA (Hibernate)** and **MySQL**. It lets you create, read, update and delete employee records.

## Tech Stack

- Java 17+
- Spring Boot 3.x
- Spring Web
- Spring Data JPA (Hibernate)
- MySQL (H2 can be used for quick testing)
- Lombok
- Maven

## Features

- Create a new employee
- Get all employees
- Update an existing employee
- Delete an employee
- Layered architecture: Controller → Service → Repository → Database

## Project Structure

```
src/main/java/com/roshan/employee
├── controller    # REST endpoints (EmployeeController)
├── service       # Business logic (EmployeeService)
├── repository    # Database access (EmployeeRepository)
├── entity        # JPA entity (Employee)
└── EmployeeApplication.java
```

## Getting Started

### Prerequisites

- JDK 17 or higher
- Maven 3.8+
- MySQL running locally

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>
```

### 2. Create the database

```sql
CREATE DATABASE employee_db;
```

### 3. Configure `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> Tables are created automatically by Hibernate. Never commit your real password to GitHub.

### 4. Run the application

```bash
mvn spring-boot:run
```

The app starts at `http://localhost:8080`.

## API Endpoints

Base URL: `/api/employees`

| Method | Endpoint              | Description         |
|--------|-----------------------|---------------------|
| GET    | `/api/employees`      | Get all employees   |
| POST   | `/api/employees`      | Create an employee  |
| PUT    | `/api/employees/{id}` | Update an employee  |
| DELETE | `/api/employees/{id}` | Delete an employee  |

### Sample Request (POST `/api/employees`)

```json
{
  "name": "Roshan",
  "department": "IT",
  "baseSalary": 50000
}
```

### Sample Response (201 Created)

```json
{
  "id": 1,
  "name": "Roshan",
  "department": "IT",
  "baseSalary": 50000.0
}
```

## Testing with Postman

1. Set the header `Content-Type: application/json` for POST and PUT.
2. Send the requests from the table above.
3. Check the SQL printed in the console (enabled by `spring.jpa.show-sql=true`).

## Future Improvements

- [ ] Global exception handling with `@ControllerAdvice` (Employee not found → 404)
- [ ] Input validation with `@Valid`
- [ ] Pagination and sorting
- [ ] DTOs instead of exposing entities
- [ ] Spring Security with JWT
- [ ] Unit tests with JUnit 5 and Mockito
- [ ] Swagger / OpenAPI documentation
