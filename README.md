
# Transaction Compliance Ledger Service

A Spring Boot microservice that records financial transactions and automatically
flags large/suspicious transactions for compliance review.

## Tech Stack
- Java 17
- Spring Boot 3.2 (Spring Web, Spring Data JPA, Validation)
- H2 in-memory database (default) — swappable for SQL Server
- JUnit 5 + Mockito + MockMvc for unit/integration tests
- Maven

## Architecture
```
Controller (REST layer) -> Service (business logic + compliance rule)
                         -> Repository (Spring Data JPA) -> Database
```
- **Compliance rule**: any transaction with amount >= `compliance.flag-threshold`
  (default 10,000, configurable in `application.properties`) is automatically
  marked `FLAGGED` instead of `APPROVED`, simulating a basic surveillance check.
- Global exception handling (`@RestControllerAdvice`) returns consistent JSON
  error responses for not-found and validation errors.
- Bean Validation (`jakarta.validation`) enforces required fields on input DTOs.

## Prerequisites
- JDK 17+
- Maven 3.8+ (or use an IDE like IntelliJ/Eclipse with built-in Maven support)
- Internet access on first build (Maven downloads dependencies)

## How to Run
```bash
mvn spring-boot:run
```
The service starts on `http://localhost:8080`.
H2 console (optional, for viewing data): `http://localhost:8080/h2-console`
(JDBC URL: `jdbc:h2:mem:ledgerdb`, user: `sa`, blank password)

## Run Tests
```bash
mvn test
```

## Switching to SQL Server
1. Uncomment the `mssql-jdbc` dependency in `pom.xml`.
2. In `application.properties`, comment out the H2 block and uncomment the
   SQL Server block, updating the connection string/credentials for your instance.
3. Re-run `mvn spring-boot:run`.

## Sample API Calls

**Create a transaction (auto-approved, below threshold)**
```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{"accountId":"ACC-1001","amount":500.00,"currency":"USD","type":"DEBIT","description":"ATM withdrawal"}'
```

**Create a transaction (auto-flagged, at/above threshold)**
```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{"accountId":"ACC-1001","amount":25000.00,"currency":"USD","type":"CREDIT","description":"Large wire transfer"}'
```

**Get all transactions**
```bash
curl http://localhost:8080/api/transactions
```

**Get only flagged transactions (for compliance review)**
```bash
curl http://localhost:8080/api/transactions/flagged
```

**Update a transaction's status after review**
```bash
curl -X PUT http://localhost:8080/api/transactions/1/status \
  -H "Content-Type: application/json" \
  -d '{"status":"APPROVED"}'
```

## Possible Extensions (good talking points in an interview)
- Add Spring Security with basic auth / JWT for endpoint protection
- Add pagination & sorting to `GET /api/transactions`
- Add an audit log table for status change history
- Externalize the flag-threshold rule into a rules engine for multiple compliance checks
- Containerize with Docker and add a docker-compose file for SQL Server
