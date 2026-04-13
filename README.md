# Railway Reservation System

A Spring Boot MVC web application for railway ticket booking with role-based access control.

## Tech Stack

- Java 17, Spring Boot 3.2, Spring MVC, Spring Security, Spring Data JPA
- MySQL, Thymeleaf, Bootstrap 5, Lombok, Maven

## Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.0+

## Database Setup

1. Start MySQL and run:

```sql
CREATE DATABASE railway_db;
```

2. Update credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

The schema and sample data are auto-loaded from `schema.sql` and `data.sql` on startup.

## Build & Run

```bash
# Build
mvn clean package

# Run
mvn spring-boot:run
# or
java -jar target/railway-reservation-1.0.0.jar
```

App runs at: http://localhost:8080

## Default Credentials

| Role      | Username | Password |
|-----------|----------|----------|
| Admin     | admin    | password |
| Passenger | john     | password |

> Both accounts use the same default password `password`. Change them after first login. You can also register new passenger accounts via `/register`.

## Key URLs

| URL                    | Description              |
|------------------------|--------------------------|
| `/`                    | Home page                |
| `/register`            | User registration        |
| `/login`               | Login                    |
| `/trains/search`       | Search trains            |
| `/pnr`                 | PNR status check         |
| `/bookings/history`    | Booking history          |
| `/admin/dashboard`     | Admin dashboard          |
| `/admin/trains`        | Manage trains            |
| `/admin/schedules`     | Manage schedules         |
| `/admin/bookings`      | View all bookings        |
| `/admin/users`         | View all users           |

## Refund Policy

| Days to Departure | Refund % |
|-------------------|----------|
| 7+ days           | 90%      |
| 3–6 days          | 75%      |
| 1–2 days          | 50%      |
| Same day          | 0%       |

## Project Structure

```
src/main/java/com/railway/
├── RailwayApplication.java
├── controller/        # MVC Controllers
├── service/           # Business logic
├── repository/        # JPA Repositories
├── model/             # JPA Entities
├── dto/               # Data Transfer Objects
├── security/          # Spring Security config
└── util/              # PNR generator

src/main/resources/
├── templates/         # Thymeleaf HTML
│   ├── admin/
│   ├── passenger/
│   ├── auth/
│   ├── error/
│   └── fragments/
├── static/css/js/
├── application.properties
├── schema.sql
└── data.sql
```
