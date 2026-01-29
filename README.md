# 📝 DevTiro Task Management Application

A full-stack task (to-do) management application built using **Java, Spring Boot, and Docker**, following clean architecture principles and REST API best practices.

This project was developed by following a comprehensive hands-on tutorial and enhanced through debugging, refactoring, and real-world backend problem solving.

✅ **Project Status:** Completed (100%)

---

## 🚀 Features

- Create a task with title, description, due date, and priority
- View all tasks sorted by creation time
- Update existing tasks
- Mark tasks as complete or reopen them
- Delete tasks with confirmation
- Validation with meaningful error messages
- Global exception handling
- Dockerized UI integration for end-to-end testing

---

## 🏗️ Architecture Overview

The application follows a **layered architecture**:


### Layers Explained
- **Presentation Layer**
    - REST controllers
    - DTOs with validation
- **Service Layer**
    - Business logic
    - Transaction boundaries
- **Persistence Layer**
    - JPA entities
    - Repository interfaces
- **Infrastructure**
    - H2 in-memory database
    - Dockerized frontend UI

---

## 🧠 Domain Model

### Task Entity
Each task contains:
- `id` (UUID)
- `title` (required)
- `description` (optional, max 1000 chars)
- `dueDate`
- `status` (`OPEN`, `COMPLETE`)
- `priority` (`HIGH`, `MEDIUM`, `LOW`)
- `createdAt`
- `updatedAt`

Enums are used instead of booleans for better extensibility.

---

## 🌐 REST API Design

Base path:

### Endpoints

| Method | Endpoint | Description |
|------|--------|------------|
| POST | `/api/v1/tasks` | Create a task |
| GET | `/api/v1/tasks` | List all tasks |
| PUT | `/api/v1/tasks/{id}` | Update a task |
| DELETE | `/api/v1/tasks/{id}` | Delete a task |

### HTTP Status Codes
- `201 Created` – Task created successfully
- `200 OK` – Successful fetch/update
- `204 No Content` – Task deleted
- `400 Bad Request` – Validation or domain errors

---

## 📦 Tech Stack

### Backend
- Java 25
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Jakarta Validation

### Tooling
- Apache Maven
- Docker & Docker Compose
- IntelliJ IDEA
- Git & GitHub

### Frontend
- Prebuilt Dockerized UI (DevTiro)

---

## 🐳 Running the Application

### Prerequisites
- JDK 25
- Docker & Docker Compose
- IntelliJ IDEA (or any Java IDE)

### Steps

1. Start the backend:
   ```bash
   ./mvnw spring-boot:run
   
2. Start the UI:
    `docker-compose up`

3. Open browser:
   http://localhost:3000
