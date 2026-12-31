# ApplyTrail AI

ApplyTrail AI is a job application tracking platform built using
Java, Spring Boot and PostgreSQL.

The application helps job seekers organize their job applications,
manage application details and track recruitment progress through
REST APIs.

## Project Status

Currently under development — Phase 2: Database Integration.

## Features Implemented

- Create a job application
- Retrieve all job applications
- Retrieve a job application by ID
- Update existing job application details
- Delete a job application
- Handle missing records with HTTP 404 responses
- PostgreSQL database integration
- Automatic primary key generation
- Persistent data storage
- Layered backend architecture

## Technology Stack

| Technology | Purpose |
| ------------ | --------- |
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object Relational Mapping |
| PostgreSQL | Relational database |
| JDBC | Database connectivity |
| Maven | Dependency management |
| Postman | API testing |
| Git & GitHub | Version control |

## System Architecture

```mermaid
flowchart TD
    A[Client / Postman] --> B[JobController]
    B --> C[JobService]
    C --> D[JobRepository]
    D --> E[Spring Data JPA]
    E --> F[Hibernate ORM]
    F --> G[(PostgreSQL Database)]
```

## Architecture Layers

| Layer | Responsibility |
| ------- | ---------------- |
| Controller | Handles HTTP requests and responses |
| Service | Manages business logic |
| Repository | Performs database operations |
| Entity | Maps Java objects to database tables |
| Database | Stores application records |

## Project Structure

```text
applyTrail/
├── src/
│   ├── main/
│   │   ├── java/com/sandeep/applyTrail/
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java
│   │   │   │   └── JobController.java
│   │   │   ├── model/
│   │   │   │   └── Job.java
│   │   │   ├── repository/
│   │   │   │   └── JobRepository.java
│   │   │   ├── service/
│   │   │   │   └── JobService.java
│   │   │   └── ApplyTrailApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Database Design

Database: `applytrail_db`

Table: `jobs`

| Column | Data Type | Description |
| -------- | ----------- | ------------- |
| id | BIGINT | Auto-generated primary key |
| company_name | VARCHAR(255) | Company name |
| role | VARCHAR(255) | Job designation |
| salary | NUMERIC(38,2) | Salary amount |
| status | VARCHAR(255) | Application status |

## REST API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
| -------- | ---------- | ------------- |
| GET | /api/hello | Welcome message |
| POST | /api/jobs | Create a job application |
| GET | /api/jobs | Retrieve all applications |
| GET | /api/jobs/{id} | Retrieve by ID |
| PUT | /api/jobs/{id} | Update an application |
| DELETE | /api/jobs/{id} | Delete an application |

## Sample API Requests

### Create Job Application

`POST /api/jobs`

```json
{
    "companyName": "Amazon",
    "role": "Java Developer",
    "salary": 800000,
    "status": "Applied"
}
```

### Example Response

```json
{
    "id": 1,
    "companyName": "Amazon",
    "role": "Java Developer",
    "salary": 800000,
    "status": "Applied"
}
```

The database generates the ID automatically.

### Update Job Application

`PUT /api/jobs/1`

```json
{
    "companyName": "Amazon",
    "role": "Backend Developer",
    "salary": 1200000,
    "status": "Interview"
}
```

### Delete Job Application

`DELETE /api/jobs/1`

Expected response: `204 No Content`

## Installation and Setup

### Prerequisites

- Java 17
- PostgreSQL
- Git
- Postman (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/B-Sandeep-Raj/applytrail-ai.git
cd applytrail-ai
```

### 2. Create PostgreSQL Database

```sql
CREATE DATABASE applytrail_db;
```

### 3. Database Configuration

Configure `src/main/resources/application.properties`.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/applytrail_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 4. Configure Environment Variables

Windows PowerShell:

```powershell
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD=([System.Net.NetworkCredential]::new("", (Read-Host "Database Password" -AsSecureString))).Password
```

Linux / macOS (Bash):

```bash
export DB_USERNAME="postgres"
read -rs -p "Database Password: " DB_PASSWORD
export DB_PASSWORD
```

Keep database credentials out of version control.

### 5. Run the Application

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

### 6. Access the API

<http://localhost:8080/api/jobs>

## API Testing

| Operation | Expected HTTP Status |
| ----------- | --------------------- |
| Create | 200 OK |
| Retrieve | 200 OK |
| Update | 200 OK |
| Delete | 204 No Content |
| Missing Record | 404 Not Found |

## Development Progress

### Phase 1 — Backend Foundation

- [x] Spring Boot project initialization
- [x] REST API development
- [x] Controller and Service layers
- [x] Object-oriented programming
- [x] Constructor dependency injection
- [x] CRUD operations
- [x] Manual API testing using Postman

### Phase 2 — Database Integration

- [x] PostgreSQL installation and configuration
- [x] Database connectivity
- [x] Spring Data JPA integration
- [x] Hibernate ORM
- [x] Entity mapping
- [x] Repository layer
- [x] Automatic ID generation
- [x] Replace in-memory storage with PostgreSQL
- [x] Verify data persistence after application restart
- [ ] Verify database-backed update and delete operations

### Phase 3 — Backend Enhancements

- [x] Request DTO implementation
- [x] Input validation using Jakarta Validation
- [x] Global exception handling
- [x] Custom JobNotFoundException
- [x] HTTP 400 and 404 error responses
- [x] Manual API testing using Postman
- [ ] Response DTO implementation
- [ ] Duplicate application prevention
- [ ] Search and filtering
- [ ] Pagination and sorting

### Phase 4 — Security

- [ ] Spring Security
- [ ] User registration and login
- [ ] Password hashing
- [ ] JWT authentication
- [ ] Role-based authorization
- [ ] User-level data isolation

### Phase 5 — Frontend

- [ ] React and TypeScript
- [ ] Responsive dashboard
- [ ] Application management
- [ ] Interview scheduling
- [ ] Application analytics

### Phase 6 — AI Integration

- [ ] Spring AI
- [ ] Resume parsing
- [ ] Large Language Model integration
- [ ] Vector embeddings
- [ ] pgvector integration
- [ ] Semantic job matching
- [ ] RAG-based career assistant
- [ ] AI-powered skill gap analysis

### Phase 7 — Production Engineering

- [ ] JUnit and Mockito testing
- [ ] Integration testing
- [ ] Database migrations
- [ ] Redis caching
- [ ] Docker containerization
- [ ] GitHub Actions CI/CD
- [ ] Performance testing
- [ ] Monitoring and logging
- [ ] Cloud deployment

## Current Limitations

- Authentication and authorization are pending.
- Application records are not yet isolated by user.
- Input validation is limited.
- Automated test coverage is pending.
- Frontend and AI features are under development.
- The application is intended for local development.

## Author

**B. Sandeep Raj**

Engineering Student | Aspiring Software Engineer

GitHub: [B-Sandeep-Raj](https://github.com/B-Sandeep-Raj)
