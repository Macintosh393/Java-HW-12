# SpaceTravel Booking System

A simple Java application designed to manage client bookings for interplanetary flights. This is a learning project demonstrating the integration of Hibernate (JPA), Flyway migrations, and an H2 database using Gradle.

## Tech Stack
* **Java** 17+
* **Hibernate / JPA** - ORM framework
* **Flyway** - Database migration tool
* **H2 Database** - Lightweight embedded/file database
* **Gradle** - Build and dependency management
* **Lombok** - Boilerplate code reduction

## Database Schema

The system uses three main entities:
1. **Client**: Represents the passenger (`id`, `name`).
2. **Planet**: Represents flight destinations (`id` (e.g. `EAR`, `MARS`), `name`).
3. **Ticket**: Tracks flights booked by clients (`id`, `created_at`, `client`, `fromPlanet`, `toPlanet`).

All tables are created and seeded automatically on application startup using Flyway migrations located in `src/main/resources/db/migration`.

## How to Run the Project

1. **Clone the repository.**
2. Make sure you have Gradle installed (or use the wrapper `./gradlew`).
3. Compile the project:
   ```bash
   ./gradlew compileJava
   ```
4. Run the main class `io.github.Macintosh393.Main` using your IDE (e.g., IntelliJ IDEA) or add an application execution configuration.

## Database Connection (DBeaver / H2 Console)

To view the database contents in DBeaver:
1. Use the **H2 (Embedded) V2.1** driver.
2. Provide the absolute path to the database file in the JDBC URL:
   ```text
   jdbc:h2:C:/path/to/your/project/Java-HW-12/mydb;AUTO_SERVER=TRUE
   ```
   *Note: Using `AUTO_SERVER=TRUE` allows both the Java app and DBeaver to connect to the database simultaneously.*
