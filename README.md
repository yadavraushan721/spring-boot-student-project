# 🚀 Student Management System (Spring Boot)

## 📌 Project Overview

This is a **Spring Boot backend project** that provides REST APIs for managing student data.
It follows **clean architecture and industry best practices**.

---

## 🛠️ Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven

---

## 🔥 Features

* ✅ CRUD Operations (Create, Read, Update, Delete)
* ✅ DTO (Data Transfer Object) for secure data handling
* ✅ Mapper Layer for DTO ↔ Entity conversion
* ✅ Global Exception Handling
* ✅ Validation using Jakarta Validation
* ✅ JPQL & Native Queries
* ✅ Clean Layered Architecture

---

## 🏗️ Project Structure

```
controller → service → repository → database
           ↓
         mapper
           ↓
           dto
```

---

## 📡 API Endpoints

### 🔹 Create Student

POST /api/student

### 🔹 Get All Students

GET /api/students

### 🔹 Get Student By ID

GET /api/student/{id}

### 🔹 Update Student

PUT /api/student/{id}

### 🔹 Delete Student

DELETE /api/student/{id}

---

## 🔐 Validation Example

* Name must not be empty
* Name length: 2–20 characters
* Age must be ≥ 18

---

## ⚠️ Exception Handling

* Custom Exception: `StudentNotFoundException`
* Global Handler using `@ControllerAdvice`

---

## 🔄 Flow

Client → Controller → Service → Mapper → Repository → Database → Response

---

## 🎯 Key Concepts Used

* Spring Boot Auto Configuration
* REST API Design
* JPA & Hibernate
* DTO Pattern
* Exception Handling
* Validation
* Clean Code Practices

---

## 🚀 How to Run

1. Clone the repository
2. Open in Eclipse / STS
3. Configure MySQL in `application.properties`
4. Run the main class

---

## 👨‍💻 Author

Developed as a **Spring Boot learning & practice project** to demonstrate backend development skills.

---

## ⭐ Future Enhancements

* Add Spring Security (JWT)
* Swagger API Documentation
* Docker Deployment
