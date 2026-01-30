# Product Service Application

This is a Spring Boot application developed to manage products using REST APIs.
The application follows a clean layered architecture (Controller → Service → Repository)
and demonstrates best practices such as DTO usage, validation, pagination, soft delete,
and exception handling.

---

## Overview

The Product Service allows clients to:
- Create a new product
- Retrieve a product by ID
- Retrieve all products with pagination, sorting, and filtering
- Update a product (full update using PUT)
- Partially update a product (PATCH)
- Delete a product using soft delete (logical deletion)

The application uses MySQL as the database and Spring Data JPA for persistence.

---

## Technology Stack

- Java 21
- Spring Boot 3+
- Spring Data JPA
- MySQL
- Maven
- Swagger / OpenAPI
- JUnit & Mockito for testing

---

## Project Architecture

The project follows a layered architecture:

- Controller Layer  
  Handles HTTP requests and responses.

- Service Layer  
  Contains business logic and transaction management.

- Repository Layer  
  Interacts with the database using Spring Data JPA.

- DTO Layer  
  Separates API contracts from internal entity models.

- Mapper Layer  
  Converts DTOs to entities and entities to DTOs.

---

## Prerequisites

Ensure the following are installed on your system:

- Java 21
- Maven 3.9 or higher
- MySQL 8 or higher

Verify installation:

```cmd
java -version
mvn -version
mysql --version
