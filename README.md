# ProyectPilot API

## Description

ProyectPilot is a REST API developed with Spring Boot for project management. It allows the administration of users, roles, companies, projects, sprints, tasks, requirements, incidents, documents and authentication using JWT.

The project follows a layered architecture and uses DTOs, MapStruct, Spring Security and MySQL.

---

## Technologies

- Java 17
- Spring Boot 3.4.10
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- JWT
- MapStruct
- Lombok
- Maven
- Swagger OpenAPI

---

## Project Structure

```
src
├── config
├── controller
├── dtoRequest
├── dtoResponse
├── entity
├── enums
├── exception
├── mapper
├── repository
├── security
├── service
└── util
```

---

## Features

- JWT Authentication
- User Management
- Role Management
- Company Management
- Project Management
- Sprint Management
- Task Management
- Requirement Management
- Incident Management
- Document Management
- REST API
- Swagger Documentation

---

## Installation

Clone the repository

```bash
git clone https://github.com/TU_USUARIO/proyectPilot.git
```

Go to the project

```bash
cd proyectPilot
```

Configure the database in

```
application.properties
```

Run the project

```bash
mvn spring-boot:run
```

---

## API Documentation

Swagger UI

```
http://localhost:8082/swagger-ui/index.html
```

---

## Authentication

Login endpoint

```
POST /auth/login
```

Example request

```json
{
  "email": "user@email.com",
  "password": "12345678"
}
```

The API returns a JWT token that must be sent in the Authorization header.

```
Authorization: Bearer YOUR_TOKEN
```

---

## Database

Database Engine

```
MySQL
```

---

## Author

Oscar Leandro Espitia Zamora

Email

```
cyrusjaredblack76@gmail.com
```

---

## License

Apache License 2.0