Product Management System API

This is a Spring Boot backend application for managing products in a system. The API provides full CRUD functionality for products and includes global exception handling to ensure consistent and meaningful error responses. This is a backend-only project, with APIs tested using Postman.

Features

Products

Add, update, delete, and list products

Fetch product details by ID

Manage product attributes such as name, price, quantity, and status

Global Exception Handling

Centralized exception handling using @ControllerAdvice

Handles common exceptions such as:

Resource not found

Invalid input / validation errors

Runtime and application-specific exceptions

Returns consistent and structured error responses

Tech Stack

Backend: Java, Spring Boot

Database: MySQL

Build Tool: Maven

API Testing: Postman

Prerequisites

Java 11+ installed

Maven installed

MySQL installed and running

Configuration

Update src/main/resources/application.properties with your MySQL credentials:

spring.jpa.hibernate.ddl-auto=update
spring.datasource.url=jdbc:mysql://localhost:3306/product_management_system?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

server.port=8080
spring.jpa.show-sql=true
