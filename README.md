# Spring Boot Microservices

A production-ready Spring Boot Microservices project demonstrating **User Service**, **Product Service**, and **Order Service** using REST APIs, Spring Data JPA, PostgreSQL, Maven, and a layered architecture.

---

# Features

- User Service
- Product Service
- Order Service
- RESTful APIs
- CRUD Operations
- Bulk Create APIs
- Bulk Delete APIs
- Table TRUNCATE APIs
- PostgreSQL Database
- Spring Data JPA
- Bean Validation
- Global Exception Handling
- Maven Build
- Lombok
- Layered Architecture
- Production Ready Project Structure

---

# Technology Stack

| Technology | Version |
|------------|----------|
| Java | 17 |
| Spring Boot | 3.5.4 |
| Maven | Latest |
| PostgreSQL | 15+ |
| Spring Data JPA | Latest |
| Hibernate | Latest |
| Lombok | Latest |
| IntelliJ IDEA | Community / Ultimate |

---

# Project Structure

```
springboot-microservices
│
├── user-service
│
├── product-service
│
├── order-service
│
└── README.md
```

Each service follows the same layered architecture.

```
src
└── main
    ├── java
    │
    └── com.springboot.<service_name>
        │
        ├── controller
        ├── entity
        ├── repository
        ├── service
        ├── exception
        └── <ServiceApplication>.java
        │
        └── resources
             └── application.properties
```

---

# Prerequisites

Install the following software.

- Java 17
- Maven
- PostgreSQL
- IntelliJ IDEA
- Git

Verify installation.

```
java -version
```

```
mvn -version
```

```
git --version
```

---

# Clone Repository

```
git clone https://github.com/<your-github-username>/springboot-microservices.git
```

```
cd springboot-microservices
```

---

# Create PostgreSQL Databases

Open PostgreSQL.

Create databases.

```sql
CREATE DATABASE springuserdb;

CREATE DATABASE springproductdb;

CREATE DATABASE springorderdb;
```

Verify.

```sql
\l
```

---

# Configure Database

## User Service

application.properties

```properties
server.port=8081

spring.application.name=user-service

spring.datasource.url=jdbc:postgresql://localhost:5432/springuserdb
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## Product Service

```properties
server.port=8082

spring.application.name=product-service

spring.datasource.url=jdbc:postgresql://localhost:5432/springproductdb
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## Order Service

```properties
server.port=8083

spring.application.name=order-service

spring.datasource.url=jdbc:postgresql://localhost:5432/springorderdb
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# Build Project

For each service.

```
cd user-service

mvn clean install
```

```
cd product-service

mvn clean install
```

```
cd order-service

mvn clean install
```

---

# Run Services

## User Service

```
mvn spring-boot:run
```

Runs on

```
http://localhost:8081
```

---

## Product Service

```
mvn spring-boot:run
```

Runs on

```
http://localhost:8082
```

---

## Order Service

```
mvn spring-boot:run
```

Runs on

```
http://localhost:8083
```

---

# User Service APIs

## Create User

POST

```
/api/users
```

---

## Bulk Create Users

POST

```
/api/users/bulk
```

---

## Get All Users

GET

```
/api/users
```

---

## Get User By ID

GET

```
/api/users/{id}
```

---

## Update User

PUT

```
/api/users/{id}
```

---

## Delete User

DELETE

```
/api/users/{id}
```

---

## Bulk Delete Users

DELETE

```
/api/users/bulk
```

---

## TRUNCATE Users Table

DELETE

```
/api/users
```

---

# Product Service APIs

## Create Product

POST

```
/api/products
```

---

## Bulk Create Products

POST

```
/api/products/bulk
```

---

## Get All Products

GET

```
/api/products
```

---

## Get Product By ID

GET

```
/api/products/{id}
```

---

## Update Product

PUT

```
/api/products/{id}
```

---

## Delete Product

DELETE

```
/api/products/{id}
```

---

## Bulk Delete Products

DELETE

```
/api/products/bulk
```

---

## TRUNCATE Products Table

DELETE

```
/api/products
```

---

# Order Service APIs

## Create Order

POST

```
/api/orders
```

---

## Bulk Create Orders

POST

```
/api/orders/bulk
```

---

## Get All Orders

GET

```
/api/orders
```

---

## Get Order By ID

GET

```
/api/orders/{id}
```

---

## Update Order

PUT

```
/api/orders/{id}
```

---

## Delete Order

DELETE

```
/api/orders/{id}
```

---

## Bulk Delete Orders

DELETE

```
/api/orders/bulk
```

---

## TRUNCATE Orders Table

DELETE

```
/api/orders
```

---

# API Testing

You can test APIs using:

- Postman
- Bruno
- cURL
- Insomnia

---

# Maven Commands

Clean

```
mvn clean
```

Compile

```
mvn compile
```

Package

```
mvn package
```

Install

```
mvn install
```

Run

```
mvn spring-boot:run
```

Test

```
mvn test
```

---

# Git Commands

Initialize

```
git init
```

Add files

```
git add .
```

Commit

```
git commit -m "Initial Commit"
```

Create Branch

```
git checkout -b main
```

Add Remote

```
git remote add origin https://github.com/<your-github-username>/springboot-microservices.git
```

Push

```
git push -u origin main
```

---

# Future Enhancements

- Spring Cloud Gateway
- Eureka Service Registry
- Spring Cloud Config
- Docker
- Docker Compose
- Kubernetes
- Jenkins CI/CD
- SonarQube
- Swagger / OpenAPI
- Resilience4j
- Kafka
- RabbitMQ
- Redis
- Zipkin
- Prometheus
- Grafana
- AWS Deployment
- Terraform Infrastructure as Code

---

# Author

**Manjunath V**

GitHub:
https://github.com/manjunath031984

---

# License

This project is licensed under the MIT License.

---

# Support

If you found this repository useful:

- Star this repository
- Fork this repository
- Share it with others

Happy Coding!