# Dream Dev User Management

A user management REST API built with Spring Boot Dependencies and MongoDB, providing essential authentication and user lifecycle management capabilities.
This project aims to introduce students into maven and give them a softlanding when learning spring boot

## Table of Contents

- [What It Does](#what-it-does)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
  - [Installation](#installation)
  - [Building the Project](#building-the-project)
  - [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
  - [Register a User](#register-a-user)
  - [Login](#login)
  - [Logout](#logout)
- [Project Structure](#project-structure)
- [Technology Stack](#technology-stack)
- [Testing](#testing)
- [Contributing](#contributing)
- [Support](#support)

## What It Does

Dream Dev User Management is a production-ready REST API that handles core user management operations. It provides secure user registration, authentication, and session management with built-in error handling and validation.

## Features

- **User Registration** - Create new user accounts with email validation
- **User Authentication** - Secure login with email and password verification
- **Session Management** - Track user login/logout status
- **Duplicate Prevention** - Prevent duplicate email registrations
- **Error Handling** - Comprehensive exception handling with meaningful error messages
- **MongoDB Integration** - Persistent data storage with MongoDB
- **Standardized API Responses** - Uniform response format across all endpoints
- **Unit & Integration Tests** - Comprehensive test coverage

## Prerequisites

- Java 25 or higher
- Maven 3.6+
- MongoDB 4.0+ (running and accessible)

## Getting Started

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/dreamdevUserMgmt.git
   cd dreamdevUserMgmt
   ```

2. **Configure MongoDB connection (optional):**

   Create a `application.properties` or `application.yml` file in `src/main/resources/`:

   **application.properties:**
   ```properties
   spring.data.mongodb.uri=mongodb://localhost:27017/dreamdev
   spring.application.name=user-management-api
   ```

   **application.yml:**
   ```yaml
   spring:
     data:
       mongodb:
         uri: mongodb://localhost:27017/dreamdev
     application:
       name: user-management-api
   ```

3. **Verify MongoDB is running:**
   ```bash
   mongosh  # or mongo for older versions
   ```

### Building the Project

```bash
mvn clean install
```

This will:
- Compile the source code
- Run all unit and integration tests
- Package the application as a JAR file

### Running the Application

```bash
mvn spring-boot:run
```

Or run the compiled JAR:
```bash
java -jar target/userManagement-1.0-SNAPSHOT.jar
```

The application will start on `http://localhost:8080` by default.

## API Endpoints

### Register a User

**Endpoint:** `POST /user`

**Request Body:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "password": "securePassword123"
}
```

**Success Response (HTTP 201):**
```json
{
  "success": true,
  "data": {
    "email": "john.doe@example.com",
    "isLoggedIn": false
  }
}
```

**Error Response (HTTP 400):**
```json
{
  "success": false,
  "data": "User with email john.doe@example.com already exists"
}
```

### Login

**Endpoint:** `PATCH /user/{email}/{password}`

**Path Parameters:**
- `email` - User's email address
- `password` - User's password

**Success Response (HTTP 201):**
```json
{
  "success": true,
  "data": {
    "email": "john.doe@example.com",
    "isLoggedIn": true
  }
}
```

**Error Response (HTTP 400):**
```json
{
  "success": false,
  "data": "Invalid details"
}
```

### Logout

**Endpoint:** `PATCH /user/{email}`

**Path Parameters:**
- `email` - User's email address

**Success Response (HTTP 201):**
```json
{
  "success": true,
  "data": {
    "email": "john.doe@example.com",
    "isLoggedIn": false
  }
}
```

**Error Response (HTTP 400):**
```json
{
  "success": false,
  "data": "User with email john.doe@example.com does not exist"
}
```

## Project Structure

```
dreamdevUserMgmt/
├── src/
│   ├── main/
│   │   ├── java/dreamdev/moniepoint/
│   │   │   ├── Main.java                          # Spring Boot entry point
│   │   │   ├── controllers/
│   │   │   │   └── UserController.java            # REST endpoints
│   │   │   ├── services/
│   │   │   │   ├── UserService.java               # Service interface
│   │   │   │   └── UserServiceImpl.java            # Service implementation
│   │   │   ├── data/
│   │   │   │   ├── models/
│   │   │   │   │   └── User.java                  # User entity
│   │   │   │   └── repositories/
│   │   │   │       └── UserRepository.java        # Data access layer
│   │   │   ├── dtos/
│   │   │   │   ├── requests/
│   │   │   │   │   └── UserRegistrationRequest.java
│   │   │   │   └── responses/
│   │   │   │       ├── ApiResponse.java           # Unified response wrapper
│   │   │   │       ├── UserRegistrationResponse.java
│   │   │   │       ├── LoginResponse.java
│   │   │   │       └── LogoutResponse.java
│   │   │   ├── exceptions/
│   │   │   │   ├── UserManagementAppException.java # Base exception
│   │   │   │   ├── DuplicateUserException.java
│   │   │   │   └── InvalidLoginDetailsException.java
│   │   │   └── utils/
│   │   │       └── Mapper.java                    # DTO/Entity mapping
│   │   └── resources/
│   │       └── application.properties             # Configuration (create this)
│   └── test/
│       └── java/dreamdev/moniepoint/
│           ├── controllers/
│           │   └── UserControllerTest.java
│           ├── services/
│           │   └── UserServiceImplTest.java
│           └── data/
│               └── repositories/
│                   └── UserRepositoryTest.java
├── pom.xml                                        # Maven configuration
└── README.md                                      # This file
```

## Technology Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.1.0-M3
  - Spring Web (REST API)
  - Spring Data MongoDB
- **Database:** MongoDB
- **Build Tool:** Maven
- **Dependencies:**
  - Lombok - Reduce boilerplate code
  - Spring Boot Test - Unit and integration testing
  - Spring Boot WebMVC Test - Controller testing
  - Spring Boot Web - Spring Rest Controller
  - Spring Data MongoDB - MongoDB integration

## Testing

Run all tests:
```bash
mvn test
```

Run specific test class:
```bash
mvn test -Dtest=UserServiceImplTest
```

Run with coverage:
```bash
mvn test jacoco:report
```

The project includes:
- **Unit Tests** - `UserServiceImplTest.java`
- **Integration Tests** - `UserRepositoryTest.java`
- **Controller Tests** - `UserControllerTest.java`

## Contributing

We welcome contributions! To get started:

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/YourFeature`
3. Commit your changes: `git commit -am 'Add YourFeature'`
4. Push to the branch: `git push origin feature/YourFeature`
5. Submit a Pull Request

### Code Guidelines

- Follow standard Java naming conventions
- Write unit tests for new features
- Ensure all tests pass before submitting a PR
- Use meaningful commit messages
- Add appropriate Javadoc comments

### Reporting Issues

Found a bug? Please create an issue on GitHub with:
- Clear description of the problem
- Steps to reproduce
- Expected vs actual behavior
- Java and MongoDB versions

## Support

### Documentation

- For API documentation, see the [API Endpoints](#api-endpoints) section above
- For setup help, refer to [Getting Started](#getting-started)

### Community

- Create an issue on GitHub for bug reports and feature requests
- For questions, use GitHub Discussions

### Common Issues

**MongoDB Connection Failed:**
- Ensure MongoDB is running: `mongosh` or `mongo`
- Check connection string in `application.properties`
- Default URI: `mongodb://localhost:27017/dreamdev`

**Test Failures:**
- Ensure MongoDB is accessible during testing
- Clear Maven cache: `mvn clean`
- Check Java version: `java -version` (should be 25+)

---

**Version:** 1.0-SNAPSHOT  
**Last Updated:** March 26, 2026  
**Maintainer:** Dream Dev Team

