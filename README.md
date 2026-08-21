# Enterprise IT Asset Management System

A web-based Enterprise IT Asset Management System developed using Spring Boot and PostgreSQL to manage company electronic assets such as laptops and other IT equipment.

## Features

- Asset creation, update and deletion
- Asset search by name, type and serial number
- Asset assignment tracking
- JWT-based authentication and authorization
- Input validation and global exception handling
- Assignment history
- Audit logging
- Dashboard statistics
- Pagination and sorting
- Email notification when an asset is assigned
- File upload and download
- Excel export
- PDF export
- REST APIs
- Swagger API documentation

## Technologies Used

### Backend
- Java 24
- Spring Boot
- Spring MVC
- Spring Data JPA
- Spring Security
- JWT
- Hibernate
- Jakarta Validation

### Database
- PostgreSQL

### Tools
- IntelliJ IDEA
- Maven
- Git
- GitHub
- Postman
- Swagger / OpenAPI

### Libraries
- Apache POI
- iText PDF
- JavaMail
- JJWT

## Project Structure

src/main/java/com/company/enterpriseitassetmanagement/

├── config  
├── controller  
├── entity  
├── exception  
├── history  
├── repository  
├── security  
├── service  
├── user  
└── util

## Main APIs

### Asset APIs

GET `/assets`

POST `/assets`

PUT `/assets/{id}`

DELETE `/assets/{id}`

### Search

GET `/assets/search/name`

GET `/assets/search/type`

GET `/assets/search/serial`

### Dashboard

GET `/assets/dashboard`

### Pagination

GET `/assets/page`

### File Management

POST `/assets/upload/{id}`

GET `/assets/download/id/{id}`

### Export

GET `/assets/export/excel`

GET `/assets/export/pdf`

## Security

The application uses Spring Security and JWT authentication.

Sensitive configuration such as database credentials and email credentials is stored using environment variables instead of committing passwords directly to GitHub.

Example:

spring.datasource.username=${DB_USERNAME}

spring.datasource.password=${DB_PASSWORD}

spring.mail.username=${MAIL_USERNAME}

spring.mail.password=${MAIL_PASSWORD}

## Database

The application uses PostgreSQL.

Database name:

enterprise_asset_db

Hibernate is configured to automatically update the database schema during development.

## Running the Project

1. Clone the repository.

2. Configure the required environment variables.

3. Create the PostgreSQL database.

4. Start the Spring Boot application.

5. Access the APIs through Postman or Swagger.

## API Documentation

Swagger UI is available at:

/swagger-ui/index.html

## Project Highlights

This project demonstrates practical implementation of:

- REST API development
- Database integration
- Authentication and authorization
- JWT security
- CRUD operations
- File management
- Email integration
- Audit logging
- Exception handling
- Validation
- Reporting and data export

## Author

Vennela Maisan