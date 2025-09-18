# Event Registration - Spring Boot

## Quick start

1. Create PostgreSQL database:
   - `CREATE DATABASE eventdb;`

2. Update `src/main/resources/application.properties` with your DB credentials and change `app.jwt.secret`.

3. Build and run:
   - `mvn clean package`
   - `java -jar target/event-registration-0.0.1-SNAPSHOT.jar`

Default admin created on startup: username `admin`, password `adminpass` (change before production).

APIs:
- POST /api/auth/signup
- POST /api/auth/login
- CRUD on /api/events (secured)

