# Cab Broking App

Full-stack cab booking platform with a Spring Boot backend, React frontend, PostgreSQL database, JWT authentication, route mapping, and payment-ready integrations.

## Tech Stack

- Backend: Spring Boot 3.2, Spring Security, Spring Data JPA, WebSocket, JWT
- Frontend: React, React Router, Axios, Framer Motion, Leaflet
- Database: PostgreSQL (primary), H2 (dev profile)
- Tooling: Maven, npm, Docker Compose

## Project Structure

- `backend/` - Spring Boot REST API
- `frontend/` - React app UI
- `docker-compose.yml` - Multi-container local setup
- `seed_data.sql` - Optional seed data

## Prerequisites

### Local (without Docker)

- Java 17+ (Java 21 works)
- Maven 3.9+
- Node.js 18+ and npm
- PostgreSQL 15+

### Docker option

- Docker Desktop (with Compose)

## Configuration

Backend config is in `backend/src/main/resources/application.properties`.

Default DB settings:

- URL: `jdbc:postgresql://localhost:5432/cab_booking`
- Username: `postgres`
- Password: set in your local properties file

Important:

- Keep secrets (JWT, Stripe key, DB password) out of git in production.
- For production, move secrets to environment variables.

## Run Locally (Recommended)

### 1) Start PostgreSQL

Create DB if needed:

```powershell
$env:PGPASSWORD='YOUR_PASSWORD'
& 'C:\Program Files\PostgreSQL\18\bin\createdb.exe' -h localhost -p 5432 -U postgres cab_booking
```

### 2) Run backend

```powershell
Set-Location backend
mvn spring-boot:run
```

If Maven is not installed globally and local Maven exists:

```powershell
Set-Location backend
$env:JAVA_HOME='C:\Program Files\Java\jdk-21.0.10'
$env:Path="C:\Cab\Cab_Booking_App\Cab_Booking_App\Cab_Booking_App\.tools\apache-maven-3.9.11\bin;$env:Path"
mvn spring-boot:run
```

Backend URL:

- `http://localhost:8080`

### 3) Run frontend

Open a new terminal:

```powershell
Set-Location frontend
npm install
npm start
```

Frontend URL:

- `http://localhost:3000`

## Run with Docker Compose

From project root:

```powershell
docker compose up --build
```

Services:

- Frontend: `http://localhost:3000`
- Backend: `http://localhost:8080`
- Postgres: `localhost:5432`

Note: `docker-compose.yml` uses `postgres/password` by default for containerized DB.

## Development Profile (H2)

A dev profile is available at `backend/src/main/resources/application-dev.properties`.

Run backend with H2 in-memory DB:

```powershell
Set-Location backend
mvn spring-boot:run "-Dspring-boot.run.profiles=dev"
```

H2 console:

- `http://localhost:8080/h2-console`

## API Quick Start

Base URL:

- `http://localhost:8080/api`

Auth endpoints:

- `POST /auth/register`
- `POST /auth/login`

Ride endpoint example:

- `POST /rides/book`

Swagger (if enabled):

- `http://localhost:8080/swagger-ui/index.html`

## Troubleshooting

### CORS error from frontend

- Ensure backend is running and allows `http://localhost:3000`.
- Restart backend after security config changes.

### Port already in use

- Backend: free port `8080`
- Frontend: free port `3000`

Windows check:

```powershell
Get-NetTCPConnection -LocalPort 8080 -State Listen
Get-NetTCPConnection -LocalPort 3000 -State Listen
```

### PostgreSQL auth errors

- Verify DB user/password in `application.properties`.
- Ensure `cab_booking` DB exists.
- Confirm PostgreSQL service is running.

```powershell
Get-Service | Where-Object {$_.Name -match 'postgres'}
```

## Build

Frontend production build:

```powershell
Set-Location frontend
npm run build
```

Backend package:

```powershell
Set-Location backend
mvn clean package
```

## License

For internal/project use unless a separate license file is added.
