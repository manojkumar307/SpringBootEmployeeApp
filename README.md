# SpringBootAppExample

A simple Spring Boot web application for submitting and saving employee records to a MySQL database using Spring Web MVC, Thymeleaf, and Spring Data JPA.

## Tech Stack

- **Java:** 17+
- **Spring Boot:** 4.2.0
- **Web & View:** Spring Web MVC, Thymeleaf
- **Data & Persistence:** Spring Data JPA, Hibernate
- **Database:** MySQL 8
- **Build Tool:** Maven (Maven Wrapper included)

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/example/
│   │       ├── Controller/
│   │       │   └── EmployeeeController.java
│   │       ├── demo/
│   │       │   ├── SpringBootAppExampleApplication.java
│   │       │   ├── Service/
│   │       │   │   └── EmployeeService.java
│   │       │   └── repository/
│   │       │       └── EmployeeRepository.java
│   │       └── entity/
│   │           └── Employee.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           └── index.html
└── test/
    └── java/com/example/demo/
        └── SpringBootAppExampleApplicationTests.java
```

## Prerequisites

- JDK 17 or higher
- MySQL Server running on `localhost:3306`

## Setup & Configuration

1. **Create the MySQL database:**

   ```sql
   CREATE DATABASE IF NOT EXISTS companydb;
   ```

   *(Hibernate is configured with `spring.jpa.hibernate.ddl-auto=update`, so the `employee` table will be created/updated automatically on startup.)*

2. **Configure `src/main/resources/application.properties`:**

   ```properties
   spring.application.name=SpringBootAppExample

   spring.datasource.url=jdbc:mysql://localhost:3306/companydb
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD

   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   ```

## Running the Application

Run `SpringBootAppExampleApplication` from your IDE, or use the Maven Wrapper from the project root:

- **Windows (PowerShell / CMD):**
  ```powershell
  .\mvnw.cmd spring-boot:run
  ```
- **macOS / Linux:**
  ```bash
  ./mvnw spring-boot:run
  ```

The server starts on `http://localhost:8080`.

## Endpoints

| Method | Path | Description |
| :--- | :--- | :--- |
| `GET` | `/` | Renders the employee input form (`index.html`) |
| `POST` | `/employee` | Saves a new employee (`name`, `age`, `gender`, `email`) to MySQL and returns the saved `Employee` as JSON |
