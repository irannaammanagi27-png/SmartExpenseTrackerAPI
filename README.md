# Smart Expense Tracker API

## Overview

Smart Expense Tracker API is a RESTful web service built using Java and Spring Boot. It allows users to manage personal expenses without requiring a database. All data is stored in memory using a Java `List`.

## Features

* Add a single expense
* Add multiple expenses
* View all expenses
* Get an expense by ID
* Filter expenses by category
* Calculate total expenses
* Calculate total expenses by category
* Delete an expense
* Input validation using Jakarta Validation
* Global exception handling
* Swagger/OpenAPI documentation
* Unit and controller tests using JUnit 5 and MockMvc

## Technology Stack

* Java 21
* Spring Boot
* Spring Web
* Spring Validation
* Maven
* Swagger (SpringDoc OpenAPI)
* JUnit 5
* Mockito
* MockMvc

## Project Structure

```text
SmartExpenseTrackerAPI/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── model/
│   │   │   ├── exception/
│   │   │   └── SmartExpenseTrackerApplication.java
│   │   └── resources/
│   └── test/
│       └── java/
│           ├── controller/
│           └── service/
├── README.md
├── AI_NOTES.md
├── pom.xml
└── mvnw
```

## Clone the Repository

```bash
git clone https://github.com/irannaammanagi27-png/SmartExpenseTrackerAPI.git
```

Move into the project directory:

```bash
cd SmartExpenseTrackerAPI
```

## Build the Project

```bash
mvn clean install
```

## Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## Run the Tests

```bash
mvn test
```

## Swagger Documentation

Once the application is running, open:

```text
http://localhost:8080/swagger-ui/index.html
```

## API Endpoints

| Method | Endpoint                        | Description                          |
| ------ | ------------------------------- | ------------------------------------ |
| POST   | `/expenses`                     | Add a new expense                    |
| POST   | `/expenses/addAll`              | Add multiple expenses                |
| GET    | `/expenses`                     | Get all expenses                     |
| GET    | `/expenses/{id}`                | Get an expense by ID                 |
| GET    | `/expenses/category/{category}` | Filter expenses by category          |
| GET    | `/expenses/total`               | Calculate total expenses             |
| GET    | `/expenses/total/{category}`    | Calculate total expenses by category |
| DELETE | `/expenses/{id}`                | Delete an expense                    |

## Sample Request

```json
{
  "id": 1,
  "title": "Lunch",
  "amount": 250.0,
  "category": "Food",
  "date": "2026-07-31"
}
```

## Validation

The application validates:

* ID is required.
* Title cannot be empty.
* Amount must be greater than zero.
* Category cannot be empty.
* Date is required.

## Exception Handling

The API returns meaningful HTTP responses for:

* **400 Bad Request** – Validation failures
* **404 Not Found** – Expense not found
* **500 Internal Server Error** – Unexpected server errors

## Author

**Iranna**
