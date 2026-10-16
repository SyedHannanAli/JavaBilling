# billing-portal

Supplier invoice and document portal built on Spring MVC (no Spring Boot).

## Run

    mvn jetty:run

The application listens on port 8080. Sign in with `POST /login`; the session
holds the signed-in user. Schema and seed data load from
`src/main/resources/schema.sql` and `data.sql` into an embedded H2 database.

## Layout

- `config` — servlet initializer, MVC and data source configuration, interceptors
- `web` — controllers
- `service` — business logic
- `dao` — JdbcTemplate data access
- `model` — plain data classes
