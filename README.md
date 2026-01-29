# 🚀 Spring Boot REST API - Product Management System

> A RESTful API built with Spring Boot demonstrating CRUD operations, microservices patterns, and best practices

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9-blue.svg)](https://maven.apache.org/)

## 📋 Overview

This project demonstrates my learning journey with Java and Spring Boot, implementing a complete REST API for product management with industry best practices.

**Learning Focus:**

- ✅ Spring Boot framework fundamentals
- ✅ RESTful API design
- ✅ JPA/Hibernate for database operations
- ✅ Dependency Injection and IoC
- ✅ Exception handling and validation
- ✅ Service layer architecture
- ✅ DTO pattern implementation

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│         REST Controllers                │
│    (ProductController, etc.)            │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│         Service Layer                   │
│    (Business Logic)                     │
└──────────────┬──────────────────────────┘
               │
               ▼
┌─────────────────────────────────────────┐
│         Repository Layer                │
│    (JPA/Hibernate)                      │
└──────────────┬──────────────────────────┘
               │
               ▼
         ┌──────────┐
         │ Database │
         │  (H2/MySQL)│
         └──────────┘
```

## 🛠️ Tech Stack

- **Java 17+** - Programming language
- **Spring Boot 3.2** - Framework
- **Spring Data JPA** - Database access
- **H2 Database** - In-memory database (dev)
- **MySQL** - Production database
- **Maven** - Build tool
- **Lombok** - Reduce boilerplate code
- **Validation API** - Input validation
- **Swagger/OpenAPI** - API documentation

## 📁 Project Structure

```
spring-boot-rest-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/learning/productapi/
│   │   │       ├── ProductApiApplication.java
│   │   │       ├── controller/
│   │   │       │   └── ProductController.java
│   │   │       ├── service/
│   │   │       │   ├── ProductService.java
│   │   │       │   └── ProductServiceImpl.java
│   │   │       ├── repository/
│   │   │       │   └── ProductRepository.java
│   │   │       ├── model/
│   │   │       │   └── Product.java
│   │   │       ├── dto/
│   │   │       │   ├── ProductDTO.java
│   │   │       │   └── ProductRequestDTO.java
│   │   │       └── exception/
│   │   │           ├── GlobalExceptionHandler.java
│   │   │           └── ResourceNotFoundException.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-prod.properties
│   └── test/
│       └── java/
│           └── com/learning/productapi/
│               └── ProductControllerTest.java
├── pom.xml
└── README.md
```

## 🚀 Features Implemented

### CRUD Operations

- ✅ **GET** `/api/products` - Get all products (with pagination)
- ✅ **GET** `/api/products/{id}` - Get product by ID
- ✅ **POST** `/api/products` - Create new product
- ✅ **PUT** `/api/products/{id}` - Update product
- ✅ **DELETE** `/api/products/{id}` - Delete product
- ✅ **GET** `/api/products/search?name={name}` - Search products

### Additional Features

- ✅ Input validation with Bean Validation
- ✅ Custom exception handling
- ✅ DTO pattern for data transfer
- ✅ Pagination and sorting
- ✅ API documentation with Swagger
- ✅ Unit and integration tests
- ✅ Logging with SLF4J
- ✅ Profile-based configuration (dev/prod)

## 📖 API Documentation

### Product Model

```json
{
  "id": 1,
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "stock": 50,
  "category": "Electronics",
  "createdAt": "2026-01-28T10:00:00",
  "updatedAt": "2026-01-28T10:00:00"
}
```

### Example Requests

**Create Product:**

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop",
    "description": "High-performance laptop",
    "price": 999.99,
    "stock": 50,
    "category": "Electronics"
  }'
```

**Get All Products:**

```bash
curl http://localhost:8080/api/products?page=0&size=10&sort=name,asc
```

**Update Product:**

```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Laptop",
    "price": 899.99
  }'
```

**Delete Product:**

```bash
curl -X DELETE http://localhost:8080/api/products/1
```

## 🏃 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.9+
- MySQL (optional, for production)

### Installation

```bash
# Clone the repository
git clone https://github.com/270803ggiztheking-rgb/spring-boot-rest-api.git
cd spring-boot-rest-api

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# Application will start on http://localhost:8080
```

### Using H2 Console (Development)

- URL: <http://localhost:8080/h2-console>
- JDBC URL: `jdbc:h2:mem:productdb`
- Username: `sa`
- Password: (empty)

### Swagger Documentation

- URL: <http://localhost:8080/swagger-ui.html>

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run with coverage
mvn test jacoco:report

# Coverage report will be in target/site/jacoco/index.html
```

## 🔧 Configuration

### application.properties (Development)

```properties
# Server
server.port=8080

# H2 Database
spring.datasource.url=jdbc:h2:mem:productdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true
```

### application-prod.properties (Production)

```properties
# MySQL Database
spring.datasource.url=jdbc:mysql://localhost:3306/productdb
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

## 📊 Learning Outcomes

Through this project, I've learned:

1. **Spring Boot Fundamentals**
   - Auto-configuration and starter dependencies
   - Application properties and profiles
   - Component scanning and bean management

2. **REST API Design**
   - HTTP methods and status codes
   - Request/Response handling
   - Content negotiation

3. **Spring Data JPA**
   - Entity mapping and relationships
   - Repository pattern
   - Query methods and JPQL

4. **Dependency Injection**
   - Constructor injection
   - Service layer separation
   - Loose coupling principles

5. **Exception Handling**
   - @ControllerAdvice for global handling
   - Custom exceptions
   - Proper error responses

6. **Validation**
   - Bean Validation annotations
   - Custom validators
   - Error message customization

## 🔮 Next Steps

- [ ] Add authentication with Spring Security
- [ ] Implement JWT tokens
- [ ] Add caching with Redis
- [ ] Create Docker container
- [ ] Add monitoring with Actuator
- [ ] Implement API versioning
- [ ] Add integration with message queue (RabbitMQ/Kafka)

## 📚 Resources Used

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [REST API Best Practices](https://restfulapi.net/)
- [Baeldung Spring Tutorials](https://www.baeldung.com/spring-tutorial)

## 👨‍💻 Author

**Learning Journey:** Transitioning from Node.js/TypeScript to Java/Spring Boot

**Background:** 8+ years in backend development with microservices architecture

**GitHub:** [270803ggiztheking-rgb](https://github.com/270803ggiztheking-rgb)

## 📄 License

This is a learning project - MIT License

---

**Status:** 🟢 Active Learning Project  
**Last Updated:** January 2026  
**Completion:** 80% (Core features implemented, enhancements in progress)
