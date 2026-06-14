# Scalable Notification Service

A high-performance, event-driven Notification Service built using Spring Boot and Apache Kafka, following real-world microservice architecture principles. The application is designed for scalability, maintainability, and multi-tenant support while leveraging reusable generic frameworks to reduce boilerplate code.

## 🚀 Features

### Microservice Architecture

* Built using Spring Boot and Kafka for asynchronous event-driven communication.
* Designed for scalability, loose coupling, and high availability.

### Global Infrastructure

* Implemented a centralized `GlobalExceptionHandler` for consistent error handling across the application.
* Added Authentication Filters and Context Holders to manage request security and user context.
* Tenant information is propagated securely throughout the request lifecycle.

### Generic Search Framework

* Developed a reusable `BaseSearchDTO<T>` supporting:

  * Pagination
  * Sorting
  * Dynamic Searching
* Used Java Reflection API to dynamically map DTO fields to entity attributes.
* Eliminated repetitive query-building logic across APIs.
* Integrated custom `ExampleMatcher` configurations for flexible and case-insensitive database searches.

### Template Management

* Implemented complete CRUD operations for notification templates.
* Added dynamic search capabilities with:

  * Case-insensitive filtering
  * Multi-tenant data isolation
  * Pagination and sorting support

## 🏗 Architectural Highlights

### Abstraction over Repetition

Instead of writing custom search and filtering logic for every endpoint, the application uses Java Generics and Reflection to create a reusable search framework that can be plugged into any entity with minimal configuration.

### Thread-Safe Tenant Context

Implemented `NotificationContextHolder` using `ThreadLocal` to securely propagate tenant-specific information across service layers, ensuring strict data isolation in a multi-tenant environment.

### Event-Driven Processing

Apache Kafka is used for asynchronous notification processing, improving system scalability and reducing service coupling.

## 🛠 Tech Stack

| Category           | Technology                  |
| ------------------ | --------------------------- |
| Language           | Java 17+                    |
| Framework          | Spring Boot                 |
| Database Access    | Spring Data JPA             |
| Messaging          | Apache Kafka                |
| Build Tool         | Maven                       |
| Query Framework    | ExampleMatcher              |
| Utility            | Java Reflection API         |
| Context Management | ThreadLocal Context Holders |

## 📂 Core Components

* Global Exception Handling
* Authentication Filters
* Notification Context Holder
* Generic Search Framework
* Dynamic Query Generation
* Template CRUD APIs
* Kafka Event Publishing & Consumption
* Multi-Tenant Support
