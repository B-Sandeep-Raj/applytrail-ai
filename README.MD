# ApplyTrail AI

A job application tracking platform built using Java and Spring Boot.
The project helps users manage job applications and track their
application status throughout the recruitment process.

## Project Status

Currently under development — Phase 1: Backend REST API.

## Features Implemented

- Create a job application
- Retrieve all job applications
- Find a job application by ID
- Update existing job application details
- Delete a job application
- Handle missing records with HTTP 404 responses

## Technology Stack

| Technology | Purpose |
| ------------ | --------- |
| Java 17 | Programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API development |
| Maven | Dependency management |
| ArrayList | In-memory data storage |
| Postman | API testing |
| Git & GitHub | Version control |

## Project Architecture

```text
Client / Postman
       |
       v
JobController
       |
       v
JobService
       |
       v
ArrayList<Job>
```

## Project Structure

```text
src/main/java/com/sandeep/applyTrail/
├── controller/
│   ├── HomeController.java
│   └── JobController.java
├── model/
│   └── Job.java
├── service/
│   └── JobService.java
└── ApplyTrailApplication.java
```

## REST API Endpoints

| Method | Endpoint | Description |
| -------- | ---------- | ------------- |
| GET | /api/hello | Welcome message |
| POST | /api/jobs | Create a job application |
| GET | /api/jobs | Retrieve all applications |
| GET | /api/jobs/{id} | Retrieve an application by ID |
| PUT | /api/jobs/{id} | Update an application |
| DELETE | /api/jobs/{id} | Delete an application |

## Sample API Request

POST /api/jobs

```json
{
    "id": 1,
    "companyName": "Amazon",
    "role": "Java Developer",
    "salary": 800000,
    "status": "Applied"
}
```

## How to Run

### Prerequisites

- Java 17
- Git
- Postman (optional)

### Start the Application

Open the project directory in a terminal.

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

### Access the API

<http://localhost:8080/api/jobs>

## API Testing

CRUD endpoints have been manually tested using Postman.

| Operation | Expected HTTP Status |
| ----------- | --------------------- |
| Create | 200 OK |
| Retrieve | 200 OK |
| Update | 200 OK |
| Delete | 204 No Content |
| Missing Record | 404 Not Found |

## Current Limitations

- Data is stored in memory using ArrayList.
- Application records are lost when the server restarts.
- IDs are currently provided by the client.
- Authentication and authorization are pending.

## Development Roadmap

- [x] Spring Boot project setup
- [x] REST API development
- [x] Model, Service and Controller layers
- [x] CRUD operations
- [x] Postman testing
- [ ] PostgreSQL database integration
- [ ] Spring Data JPA and Hibernate
- [ ] Input validation
- [ ] Global exception handling
- [ ] Authentication and authorization
- [ ] Search and pagination
- [ ] React frontend
- [ ] AI-powered resume analysis
- [ ] RAG-based career assistant
- [ ] Automated testing
- [ ] Docker and cloud deployment

## Author

**B. Sandeep Raj**

Computer Science Engineering Student

GitHub: <https://github.com/B-Sandeep-Raj>
