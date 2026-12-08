# Campus Booking

A small Spring Boot app that displays a list of campus rooms. The home page loads room data from a JSON API backed by PostgreSQL. Booking has not been added yet.

## Requirements

- Java 21
- PostgreSQL running on `localhost:5433` (change `spring.datasource.url` if your installation uses another port)
- An internet connection for the Maven wrapper to download dependencies on the first run

You do not need to install Maven separately.

## Database setup

Create a PostgreSQL database named `campus_booking`. The app uses the `postgres` database user by default; set `DB_USERNAME` if you use another user. Set `DB_PASSWORD` to that user's password before starting the app:

```bash
export DB_PASSWORD='your-postgres-password'
```

The app creates the `rooms` table and inserts sample rooms on startup. See [schema.sql](src/main/resources/schema.sql) and [data.sql](src/main/resources/data.sql).

## Run locally

From the project directory, run:

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run` instead.

Once the server starts, open [http://localhost:8080/](http://localhost:8080/) to see the room list. Stop the server with `Ctrl+C`.

If `localhost` does not open, include `:8080` in the URL and check the terminal for a message that Tomcat started on port 8080. Make sure Java 21 is installed and available through `JAVA_HOME` or your `PATH`. If startup reports a refused PostgreSQL connection, check that PostgreSQL is running and that `spring.datasource.url` uses its port.

## API

`GET /api/rooms` returns the sample rooms as JSON:

```json
[
  { "id": 1, "name": "Library Study Room A", "capacity": 4 },
  { "id": 2, "name": "Engineering Lab B", "capacity": 12 }
]
```

You can also open [http://localhost:8080/api/rooms](http://localhost:8080/api/rooms) directly or run `curl http://localhost:8080/api/rooms`.

## Tests

```bash
./mvnw test
```

The current test checks that the Spring application context starts. It needs the PostgreSQL database and `DB_PASSWORD` configured as above.
