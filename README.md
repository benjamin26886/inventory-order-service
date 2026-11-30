# Inventory & Order Management Service (WIP)

A **Java 17 & Spring Boot 3** RESTful API built with **Maven**, **Spring Data JPA / Hibernate**, **SQL**, **Layered MVC Architecture**, and **Java Multithreading** for concurrent batch order fulfillment.

> **Status:** 🚧 *Work in Progress — Day 1: Maven `pom.xml` setup and initial Spring Boot application bootstrap.*

## Development Roadmap

- [x] **Day 1:** Initialize Maven (`pom.xml`), `.gitignore`, and Spring Boot application entry point + health controller
- [ ] **Day 2:** Design JPA/Hibernate entities (`Product`, `CustomerOrder`, `OrderItem`) with `@Version` optimistic locking and SQL repositories
- [ ] **Day 3:** Build Product Catalog REST endpoints, validation DTOs, and centralized `@RestControllerAdvice` exception handling
- [ ] **Day 4:** Implement transactional Order placement service (`@Transactional`) and Layered MVC documentation
- [ ] **Day 5:** Implement Multithreaded Batch Order Processor (`ThreadPoolTaskExecutor`, `CompletableFuture`, fine-grained SKU locking)
- [ ] **Day 6:** Write JUnit 5 + Mockito unit tests and multithreaded concurrency stress tests
- [ ] **Day 7:** Containerize with multi-stage Maven `Dockerfile` and add GitHub Actions Maven CI workflow

## Tech Stack

- **Language & Build:** Java 17, Apache Maven (`pom.xml`)
- **Framework:** Spring Boot 3.2 (Spring Web MVC, Spring Data JPA, Jakarta Bean Validation)
- **ORM & Database:** Hibernate / JPA, PostgreSQL (production/Docker) & H2 (local dev/testing)
- **Concurrency:** Java `CompletableFuture`, `ThreadPoolTaskExecutor`, `ConcurrentHashMap`, `ReentrantLock`, `AtomicInteger`
- **Architecture:** Layered MVC Architecture (`Controller` -> `Service` -> `Repository` -> `Database`)
