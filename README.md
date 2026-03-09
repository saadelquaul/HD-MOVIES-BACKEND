# HD-MOVIES Backend — Microservices Streaming Platform

A **100% backend** video streaming platform built with **Spring Boot Microservices**, **Spring Cloud**, and **Docker**.

## Architecture Overview

```
                    ┌─────────────────────┐
                    │   Gateway Service   │ :8080
                    │  (Spring Cloud GW)  │
                    └─────────┬───────────┘
                              │
              ┌───────────────┼───────────────┐
              │               │               │
    ┌─────────▼─────┐  ┌─────▼─────┐  ┌──────▼──────┐
    │ Video Service │  │User Service│  │  Discovery  │
    │    :8081      │  │   :8082   │  │   :8761     │
    └───────┬───────┘  └─────┬─────┘  │  (Eureka)   │
            │                │        └─────────────┘
    ┌───────▼───────┐  ┌─────▼─────┐
    │  PostgreSQL   │  │ PostgreSQL │  ┌─────────────┐
    │   videodb     │  │  userdb    │  │Config Server│
    │    :5432      │  │   :5433   │  │   :8888     │
    └───────────────┘  └───────────┘  └─────────────┘
```

## Microservices

| Service | Port | Description |
|---------|------|-------------|
| **discovery-service** | 8761 | Eureka Server for service discovery |
| **config-service** | 8888 | Centralized configuration (Spring Cloud Config) |
| **gateway-service** | 8080 | API Gateway — single entry point |
| **video-service** | 8081 | Video content CRUD & search |
| **user-service** | 8082 | Users, watchlists & watch history |

## Tech Stack

- **Java 17** + **Spring Boot 3.2**
- **Spring Cloud** (Eureka, Gateway, Config, OpenFeign)
- **Spring Data JPA** + **PostgreSQL**
- **Lombok** + **Docker & Docker Compose**
- **JUnit 5** + **Mockito** for testing

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- Docker & Docker Compose

### Run with Docker Compose

```bash
docker-compose up --build
```

### Run Locally (development)

Start services in order:

```bash
# 1. Start PostgreSQL databases
docker-compose up postgres-video postgres-user

# 2. Discovery Service
cd discovery-service && ../mvnw spring-boot:run

# 3. Config Service
cd config-service && ../mvnw spring-boot:run

# 4. Gateway Service
cd gateway-service && ../mvnw spring-boot:run

# 5. Video Service
cd video-service && ../mvnw spring-boot:run

# 6. User Service
cd user-service && ../mvnw spring-boot:run
```

### Run Tests

```bash
./mvnw test -pl video-service
./mvnw test -pl user-service
```

## API Endpoints

### Video Service (`/api/videos`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/videos` | Create a video |
| GET | `/api/videos` | Get all videos |
| GET | `/api/videos/{id}` | Get video by ID |
| PUT | `/api/videos/{id}` | Update a video |
| DELETE | `/api/videos/{id}` | Delete a video |
| GET | `/api/videos/search?title=` | Search by title |
| GET | `/api/videos/category/{cat}` | Filter by category |
| GET | `/api/videos/type/{type}` | Filter by type |
| GET | `/api/videos/filter?category=&type=` | Filter by both |
| GET | `/api/videos/director?name=` | Search by director |
| GET | `/api/videos/year/{year}` | Filter by release year |

### User Service (`/api/users`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users` | Create a user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |

### Watchlist (`/api/watchlist`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/watchlist` | Add to watchlist |
| GET | `/api/watchlist/user/{userId}` | Get user's watchlist |
| DELETE | `/api/watchlist/user/{userId}/video/{videoId}` | Remove from watchlist |
| GET | `/api/watchlist/user/{userId}/video/{videoId}/check` | Check if in watchlist |

### Watch History (`/api/history`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/history` | Add watch history |
| GET | `/api/history/user/{userId}` | Get user's history |
| PATCH | `/api/history/{id}?progressTime=&completed=` | Update progress |
| DELETE | `/api/history/{id}` | Delete history entry |

## Video Categories

`ACTION`, `COMEDIE`, `DRAME`, `SCIENCE_FICTION`, `THRILLER`, `HORREUR`

## Video Types

`FILM`, `SERIE`

## Example Request — Create Video

```json
POST /api/videos
{
  "title": "Inception",
  "description": "A mind-bending thriller by Christopher Nolan",
  "thumbnailUrl": "https://example.com/inception.jpg",
  "trailerUrl": "https://www.youtube.com/embed/YoHD9XEInc0",
  "duration": 148,
  "releaseYear": 2010,
  "type": "FILM",
  "category": "SCIENCE_FICTION",
  "rating": 8.8,
  "director": "Christopher Nolan",
  "cast": ["Leonardo DiCaprio", "Joseph Gordon-Levitt", "Elliot Page"]
}
```
