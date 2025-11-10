# Vehicle Availability System

## Prereqs
- Java 17+
- Maven
- PostgreSQL (or use Docker compose)
- VS Code (recommended)

## Run locally (without Docker)
1. Create PostgreSQL database: `createdb vehicle_db` and ensure user/password match `application.properties`
2. In project root: `mvn clean package`
3. Run: `mvn spring-boot:run` or `java -jar target/vehicle-availability-system-1.0.0.jar`
4. Open `http://localhost:8080/` to see the GUI.

## Run with Docker Compose
1. `docker-compose up --build`
2. Open `http://localhost:8080/`

## Notes
- Sample seed data is provided in `src/main/resources/data.sql`.
- The Vehicle Status API endpoints are:
  - `GET /api/vehicles/{id}/status`
  - `POST /api/vehicles/{id}/status` (body: JSON with status, available, location, notes)
