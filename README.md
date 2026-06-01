# Enterprise Java Backend: Hibernate Foundation

## Overview
This repository serves as a technical reference for initializing and configuring a Java-based backend utilizing Hibernate ORM. It demonstrates strict enterprise architecture principles, specifically focusing on secure database connections, entity mapping, and ACID-compliant transaction isolation for Create and Read operations.

## Tech Stack
* **Language:** Java (JDK 17+)
* **ORM:** Hibernate
* **Database:** PostgreSQL
* **Security:** `io.github.cdimascio.dotenv` (Environment Variables)

## Core Architectural Implementations
This repository contains functional code for the following backend operations:

1.  **Secure Session Management:**
    * Initialization of the `SessionFactory` using programmatic configuration.
    * Integration of `.env` files to prevent hardcoding sensitive database credentials (`DB_URL`, `DB_USER`, `DB_PASS`).
    * Strict execution of the single-worker `Session` lifecycle.

2.  **Entity Mapping & Data Persistence:**
    * Database table mapping utilizing JPA annotations (`@Entity`, `@Table`, `@Id`, `@Column`).
    * Batch insertion of data using `session.persist()`.
    * Data retrieval utilizing Hibernate Query Language (HQL) arrays (`FROM Alien`).

3.  **Transaction Security (ACID Compliance):**
    * Implementation of strict isolation for both read and write operations via `beginTransaction()` and `commit()`.
    * Failsafe mechanisms utilizing `rollback()` combined with strict `.isActive()` state checks to prevent database corruption during failures.

4.  **Forensic Error Handling:**
    * Proper utilization of `Exception` payloads and `e.printStackTrace()` for forensic stack tracing via the standard error pipeline.

## Setup Instructions
1.  Clone the repository: `git clone [repository-url]`
2.  Create a `.env` file in the root directory and add your PostgreSQL credentials:
    ```env
    DB_URL=jdbc:postgresql://localhost:5432/your_database
    DB_USER=your_username
    DB_PASS=your_password
    ```
3.  Ensure your local or cloud instance of PostgreSQL is running.
4.  Execute `Main.java` to initialize the database connection and run the Create/Read scripts.

## Future Development Roadmap
* Implement complete Object-Oriented encapsulation (Getters/Setters) in the Entity class.
* Expand architectural scope to full CRUD capabilities (Update via `session.merge()` and Delete via `session.remove()`).

repository-root/
│
├── .env                         # Critical security firewall (PostgreSQL credentials)
├── .gitignore                   # Security exclusion rules
├── pom.xml                      # Maven dependencies and build parameters
├── README.md                    # System documentation and setup guide
│
└── src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── telusko/
│   │           ├── Alien.java   # JPA Entity Class (Database Mapping)
│   │           └── Main.java    # Application Entry Point & Transaction Logic
│   │
│   └── resources/
│       └── hibernate.cfg.xml    # Hibernate and connection pool configuration
│
└── test/                        # Architecture for unit and integration testing