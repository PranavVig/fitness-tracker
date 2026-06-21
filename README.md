# Fitness Tracker

A simple REST API for tracking fitness activities. Built with Spring Boot, JPA, MySQL, and JWT authentication.

## Tech Stack

- Java 21
- Spring Boot 4.1
- Spring Data JPA / Hibernate
- MySQL
- Spring Security + JWT
- Lombok
- Bean Validation

## Prerequisites

1. **Java 21** (or newer JDK)
2. **MySQL** running locally

## Database Setup

Open MySQL and run:

```sql
CREATE DATABASE fitness_tracker;
```

Update `src/main/resources/application.properties` if your MySQL username/password is different from `root` / `root`.

## Run the Application

```bash
./gradlew bootRun
```

The server starts on `http://localhost:8080`.

## API Endpoints

### Auth (no token needed)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and get JWT token |

### User (token required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users/profile` | Get logged-in user profile |
| PUT | `/api/users/profile` | Update profile |

### Activities (token required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/activities` | Create activity |
| GET | `/api/activities` | Get all activities for logged-in user |
| PUT | `/api/activities/{id}` | Update activity |
| DELETE | `/api/activities/{id}` | Delete activity |

Send the JWT token in the header:

```
Authorization: Bearer <your-token>
```

## Example Requests

**Register:**
```json
POST /api/auth/register
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

**Login:**
```json
POST /api/auth/login
{
  "email": "john@example.com",
  "password": "password123"
}
```

**Create Activity:**
```json
POST /api/activities
{
  "activityType": "Running",
  "durationMinutes": 30,
  "caloriesBurned": 250,
  "date": "2026-06-21"
}
```

## Project Structure

```
src/main/java/com/project/fitness/
├── config/          Security configuration
├── controller/      REST endpoints
├── dto/             Request and response objects
├── entity/          JPA entities (User, Activity)
├── exception/       Global error handling
├── repository/      Database access
├── security/        JWT filter and token service
└── service/         Business logic
```

## Run Tests

```bash
./gradlew test
```

Tests use an in-memory H2 database so MySQL is not required for testing.
