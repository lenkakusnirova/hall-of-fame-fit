# Hall of Fame FIT
This project is a simple client-server application developed as part of coursework at FIT CTU.
It allows users to collect, manage, and browse memorable quotes from lectures.
It demonstrates backend development using Spring Boot, REST API design, and working with a relational database.

## Repository structure
`/backend` – Spring Boot application  
`/client` – simple Python client  

## Features
- Manage users, lectures, and quotes (create, view, update, delete)
- Assign quotes to lectures and like them
- Browse quotes across lectures or by specific users
- Sort quotes by number of likes
- RESTful API for client-server communication
- Simple console client for interacting with the backend over HTTP

## Tech Stack
- Java
- Spring Boot
- JPA / Hibernate
- PostgreSQL
- Gradle
- Python (simple client)


## Database Schema
![database schema](db_schema.png)

## API Documentation
Swagger UI is available after starting the backend at:
http://localhost:8080/swagger-ui/index.html

## Running the Application
### 1. Requirements
- Java 17+
- Docker
- Python 3 (for client)

### 2. Database Setup
Run PostgreSQL using Docker:
```
docker run --name postgres-db \
  -e POSTGRES_USER=user \
  -e POSTGRES_PASSWORD=1234 \
  -e POSTGRES_DB=db \
  -p 5434:5432 \
  -d postgres
```
The database will be available on port 5434.

### 3. Run Backend
In terminal:
```
cd backend
./gradlew bootRun
```
The backend will start at: http://localhost:8080

### 4. Run Client
In terminal:
```
python3 client/hof-shell-client.py
```
