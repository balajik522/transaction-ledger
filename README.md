# 💳 Transaction Compliance Ledger Service

> A production-inspired Spring Boot REST API for recording financial transactions and automatically flagging high-value transactions for compliance review.

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge)
![H2 Database](https://img.shields.io/badge/Database-H2-blue?style=for-the-badge)
![JUnit 5](https://img.shields.io/badge/Tested-JUnit%205-success?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

---

## 📖 Overview

The **Transaction Compliance Ledger Service** is a RESTful backend application built with **Spring Boot** that simulates a financial transaction monitoring system.

It records transactions, validates incoming requests, and automatically flags transactions exceeding a configurable compliance threshold for further review.

This project demonstrates real-world backend development concepts including:

* RESTful API Design
* Layered Architecture
* Spring Data JPA
* Bean Validation
* Exception Handling
* Compliance Rule Engine
* Unit & Integration Testing

---

# ✨ Features

* Create financial transactions
* Retrieve all transactions
* Retrieve flagged transactions
* Update transaction status
* Automatic compliance monitoring
* Configurable transaction threshold
* Global exception handling
* Input validation
* In-memory H2 database
* Easily switchable to SQL Server
* Unit and integration tests

---

# 🛠 Tech Stack

| Technology      | Purpose              |
| --------------- | -------------------- |
| Java 17         | Programming Language |
| Spring Boot 3   | Backend Framework    |
| Spring Web      | REST APIs            |
| Spring Data JPA | Database Access      |
| Hibernate       | ORM                  |
| H2 Database     | Development Database |
| Maven           | Build Tool           |
| JUnit 5         | Unit Testing         |
| Mockito         | Mock Testing         |
| MockMvc         | API Testing          |

---

# 🏗 Project Architecture

```text
                Client
                   │
                   ▼
          REST Controller Layer
                   │
                   ▼
          Service Layer (Business Logic)
                   │
         Compliance Rule Engine
                   │
                   ▼
       Spring Data JPA Repository
                   │
                   ▼
              H2 Database
```

The application follows a clean layered architecture that separates responsibilities between controllers, services, repositories, and persistence.

---

# 🚨 Compliance Rule

Every transaction is evaluated automatically.

If:

Amount >= compliance.flag-threshold

(Default: **10,000**)

Then the transaction status becomes:

```text
FLAGGED
```

Otherwise:

```text
APPROVED
```

The threshold can be changed inside:

```properties
application.properties
```

---

# 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── model
│   │   ├── dto
│   │   ├── exception
│   │   └── config
│   └── resources
│       └── application.properties
│
└── test
    └── java
```

---

# ⚙ Prerequisites

* Java 17+
* Maven 3.8+
* Git

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/balajik522/transaction-ledger.git
```

```bash
cd transaction-ledger
```

---

## Run Application

```bash
mvn spring-boot:run
```

Application starts at

```text
http://localhost:8080
```

---

# 🗄 H2 Database

Open:

```text
http://localhost:8080/h2-console
```

Use:

```text
JDBC URL:
jdbc:h2:mem:ledgerdb

Username:
sa

Password:
(blank)
```

---

# 🧪 Running Tests

```bash
mvn test
```

---

# 📌 API Endpoints

| Method | Endpoint                      | Description              |
| ------ | ----------------------------- | ------------------------ |
| POST   | /api/transactions             | Create Transaction       |
| GET    | /api/transactions             | Get All Transactions     |
| GET    | /api/transactions/flagged     | Get Flagged Transactions |
| PUT    | /api/transactions/{id}/status | Update Status            |

---

# 📨 Example Request

```json
{
  "accountId": "ACC-1001",
  "amount": 25000,
  "currency": "USD",
  "type": "CREDIT",
  "description": "Large Wire Transfer"
}
```

---

# 📤 Example Response

```json
{
  "id": 1,
  "accountId": "ACC-1001",
  "amount": 25000,
  "currency": "USD",
  "type": "CREDIT",
  "status": "FLAGGED"
}
```

---

# 🔄 Switching to SQL Server

1. Add the SQL Server JDBC dependency.
2. Update `application.properties`.
3. Configure database credentials.
4. Restart the application.

No code changes are required because Spring Data JPA abstracts the persistence layer.

---

# ✅ Testing

The project includes:

* Unit Testing
* Service Layer Testing
* Controller Testing
* Integration Testing
* MockMvc Tests
* Mockito Tests

---

# 🚀 Future Improvements

* Spring Security + JWT Authentication
* Role-Based Access Control
* Docker Support
* Swagger / OpenAPI Documentation
* PostgreSQL & MySQL Support
* Pagination & Sorting
* Audit Logging
* Email Notifications
* Kafka Event Streaming
* Redis Caching
* CI/CD Pipeline using GitHub Actions

---

# 👨‍💻 Author

**Balaji K**

Backend Developer | Java | Spring Boot | REST API | SQL

GitHub:
https://github.com/balajik522

---

# 📄 License

This project is licensed under the MIT License.

---

## ⭐ If you found this project useful

Please consider giving the repository a **Star ⭐** on GitHub.
