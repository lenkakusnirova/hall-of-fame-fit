# Hall of Fame FIT
This project is a simple client-server application developed as part of coursework at FIT CTU.
It demonstrates backend development using Spring Boot, REST API design, and working with a relational database.

## Repository structure
/backend – Spring Boot application  
/client – simple Python client  

## Features
- CRUD operations for multiple entities
- Relational database model with entity relationships
- Sorting records based on number of likes
- RESTful API for client–server communication
- Simple client application interacting with the backend over HTTP

## Techstack
Java, Spring Boot, JPA / Hibernate, PostgreSQL, Gradle, Python (simple client)


## Database Sschema
![database schema](db_schema.png)

## API Documentation
Swagger UI is available at: http://localhost:8080/swagger-ui/index.html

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

### 3. Run Backend
In terminal:
```
cd backend
./gradlew bootRun
```

### 4. Run Client
In terminal:
```
python3 client/hof-shell-client.py
```
