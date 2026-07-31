# AI_NOTES

## AI Tools Used

This project was developed with assistance from ChatGPT.

## 1. AI-Generated Components

AI was used to assist with:
* Configuring Swagger/OpenAPI documentation.
* Generating sample JUnit and MockMvc test cases.
* Preparing the README.md and AI_NOTES.md documentation.

## 2. Validation and Changes Made

The AI-generated code was carefully reviewed and modified before submission.

The following changes were made manually:

* Corrected import statements and compilation errors.
* Added a default constructor to the `Expense` model for JSON deserialization.
* Updated controller endpoints to match the assignment requirements.
* Improved validation messages and exception handling.
* Refactored service methods for better readability and correctness.
* Configured Swagger for API documentation.
* Fixed Maven dependencies and project configuration.
* Verified that the application builds successfully using Maven.

## 3. AI Suggestions Not Used

The following AI suggestions were intentionally not implemented:

* Database integration (MySQL/H2) was not added because the assignment required in-memory storage.
* Spring Security and JWT authentication were excluded because they were outside the scope of the assignment.
* Docker support was not included since Swagger/OpenAPI was selected as the optional bonus feature.

## Testing Performed

The application was tested manually and functionally before submission.

* The project was executed by **right-clicking the project and selecting "Run As → Java Application"** in the IDE.
* All REST API endpoints were tested using **Postman**.
* The following endpoints were verified:

  * Add a single expense
  * Add multiple expenses
  * Retrieve all expenses
  * Retrieve an expense by ID
  * Filter expenses by category
  * Calculate total expenses
  * Calculate total expenses by category
  * Delete an expense
* Validation was tested by sending invalid request bodies and confirming that the API returned **400 Bad Request** responses with appropriate validation messages.
* Exception handling was verified by requesting and deleting non-existent expenses, confirming that the API returned **404 Not Found** responses.
* Swagger UI was used to verify that all API endpoints were correctly documented and accessible.
* The project was successfully built using Maven, and the application started without runtime errors.

## Summary

AI was used as a development assistant to improve productivity and provide implementation guidance. All AI-generated code was reviewed, modified where necessary, manually tested using Postman, and verified to meet the assignment requirements before submission.
