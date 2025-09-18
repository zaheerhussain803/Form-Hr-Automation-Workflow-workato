# Job Application Form - Spring Boot Application

## Overview
This is a Spring Boot web application that provides a job application form interface and integrates with Workato API for processing applications.

## Recent Fixes Applied

### 1. **Spring Boot Version Fixed**
- **Issue**: Invalid Spring Boot version `4.0.0-SNAPSHOT`
- **Fix**: Updated to stable version `3.2.0`

### 2. **Dependencies Updated**
- **Issue**: Missing Thymeleaf dependency for template rendering
- **Fix**: Added `spring-boot-starter-thymeleaf` dependency
- **Issue**: RestClient configuration mismatch
- **Fix**: Updated RestClientConfig to provide RestClient.Builder

### 3. **Controller Architecture Improved**
- **Issue**: Nested controller classes causing routing conflicts
- **Fix**: Separated controllers into individual classes:
  - `JobApplicationController` - Handles form submission
  - `PageController` - Handles page routing

### 4. **Form Field Consistency**
- **Issue**: Mismatch between HTML form field name and controller parameter
- **Fix**: Aligned `Job_Field` parameter name between form and controller

### 5. **Security Enhancement**
- **Issue**: Hardcoded API token in application.properties
- **Fix**: Externalized configuration using environment variables
- **Added**: `.env.example` template file

### 6. **Configuration Improvements**
- **Fix**: Proper Thymeleaf configuration
- **Fix**: Removed unnecessary snapshot repositories

## Setup Instructions

### 1. Environment Configuration
1. Copy `.env.example` to `.env`
2. Update the values in `.env` with your actual Workato API credentials:
   ```
   WORKATO_API_URL=your-actual-workato-url
   WORKATO_API_TOKEN=your-actual-api-token
   ```

### 2. Running the Application
```bash
# Using Maven wrapper
./mvnw.cmd spring-boot:run

# Or using Maven directly
mvn spring-boot:run
```

### 3. Accessing the Application
- Open your browser and navigate to: `http://localhost:5632`
- Fill out the job application form
- Submit to send data to Workato API

## Project Structure
```
src/
├── main/
│   ├── java/com/workato/com/
│   │   ├── Controllers/
│   │   │   ├── JobApplicationController.java
│   │   │   └── PageController.java
│   │   ├── Configs/
│   │   │   └── RestClientConfig.java
│   │   ├── Payloads/
│   │   │   └── JobApplicationRequest.java
│   │   └── FormApplication.java
│   └── resources/
│       ├── templates/
│       │   ├── job-form.html
│       │   └── success.html
│       └── application.properties
└── test/
    └── java/com/workato/com/
        └── FormApplicationTests.java
```

## API Integration
The application integrates with Workato API to process job applications:
- **Endpoint**: Configured via `WORKATO_API_URL` environment variable
- **Authentication**: Bearer token via `WORKATO_API_TOKEN` environment variable
- **Payload**: JSON format with Name, Email, Role, and Job_Field

## Testing
Run tests using:
```bash
./mvnw.cmd test
```

## Build
Build the application:
```bash
./mvnw.cmd clean package
```

## Notes
- The application runs on port 5632 by default
- All templates use Thymeleaf for server-side rendering
- RestClient is used for HTTP communication with Workato API
- Environment variables provide secure configuration management