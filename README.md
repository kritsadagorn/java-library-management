# Library Management System (Java + JDBC + PostgreSQL)

A small library management system built with **core Java** to demonstrate
object-oriented programming and a clean, layered architecture. It manages books,
members, and loans, persisting everything to a PostgreSQL database through plain
JDBC (no ORM, no framework — pure OOP).

## Features

- 📚 List all books and their availability
- 🔍 Search a book by title keyword
- 👤 Manage members
- 📖 Borrow a book (blocks double-borrowing of an unavailable book)
- ↩️ Return a book (updates loan record and book availability)

## Architecture

The project follows a layered design that separates concerns:

```
Main                → entry point / demo scenario
 └── LibraryService → business logic (borrow, return, search rules)
      └── *DAO      → data access layer (BookDAO, MemberDAO, LoanDAO)
           └── DatabaseConnection → JDBC connection factory
 └── Models         → Book, Member, Loan (plain data classes)
```

| Layer        | Classes                                   | Responsibility                          |
|--------------|-------------------------------------------|-----------------------------------------|
| Model        | `Book`, `Member`, `Loan`                  | Represent domain entities               |
| DAO          | `BookDAO`, `MemberDAO`, `LoanDAO`         | CRUD via prepared statements            |
| Service      | `LibraryService`                          | Business rules & orchestration          |
| Infra        | `DatabaseConnection`                      | Provide DB connections                  |
| App          | `Main`                                    | Demo / usage example                    |

## Tech Stack

- Java (JDBC)
- PostgreSQL
- PostgreSQL JDBC Driver

## Getting Started

### 1. Prerequisites

- JDK 17+ (uses text blocks)
- PostgreSQL running locally
- [PostgreSQL JDBC driver](https://jdbc.postgresql.org/download/) `.jar`
  (not committed to the repo — download it into the project folder)

### 2. Set up the database

```bash
createdb librarydb
psql -d librarydb -f schema.sql
```

### 3. Configure the connection

Connection settings are read from environment variables, with sensible
defaults for local development:

| Variable      | Default                                       |
|---------------|-----------------------------------------------|
| `DB_URL`      | `jdbc:postgresql://localhost:5433/librarydb`  |
| `DB_USER`     | `libraryuser`                                 |
| `DB_PASSWORD` | `librarypass`                                 |

```bash
export DB_URL="jdbc:postgresql://localhost:5432/librarydb"
export DB_USER="your_user"
export DB_PASSWORD="your_password"
```

### 4. Compile & run

```bash
# adjust the driver filename to the version you downloaded
javac -cp .:postgresql-42.7.12.jar *.java
java  -cp .:postgresql-42.7.12.jar Main
```

> On Windows use `;` instead of `:` as the classpath separator.

## Project Structure

```
.
├── Main.java                # Demo runner
├── LibraryService.java      # Business logic
├── Book.java / Member.java / Loan.java   # Domain models
├── BookDAO.java / MemberDAO.java / LoanDAO.java   # Data access
├── DatabaseConnection.java  # JDBC connection factory
├── schema.sql               # Database schema + sample data
└── README.md
```

## License

MIT
