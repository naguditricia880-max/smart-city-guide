# Smart City Guide

A beginner-friendly city directory built with Java 21, Spring Boot, Spring Security, Thymeleaf, and Hibernate. Visitors can browse and filter hotels, restaurants, and attractions; registered users can sign in; administrators can maintain the directory. A read-only REST API is available at `/api/places`.

## Requirements

- Java 21+
- MySQL 8+ only if using the optional MySQL profile

## Run locally

The default setup uses an embedded H2 database stored in the project's `data` folder. No separate database installation or Maven installation is needed. From the VS Code terminal, run:

```powershell
.\mvnw.cmd spring-boot:run
```

When the log reports that Tomcat started on port 8080, open <http://localhost:8080> and register an account. The wrapper downloads Maven the first time it runs.

On the first start, the app adds starter directories for Kampala and Mbale when no places for each city are already present. Prices are approximate UGX planning ranges, not live quotes; verify directly with each venue. Images link to their source pages for attribution and license details. Search for **Mbale** in the city field or choose **Mbale guide** in the navigation for the city overview and listings.

### Use MySQL instead

Create the database:

```sql
CREATE DATABASE smart_city_guide CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` in your environment, then start with the MySQL profile:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/smart_city_guide"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-local-password"
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

Do not commit real credentials.

## Make an account an administrator

New registrations receive the `ROLE_USER` role. After registering, promote a trusted account directly in your local database:

```sql
UPDATE app_users SET role = 'ROLE_ADMIN' WHERE username = 'your-username';
```

Sign out and sign in again to access the **Admin** link and manage places. Never expose administrator credentials or database access.

## REST API

`GET /api/places` returns the public directory as JSON. Optional filters:

- `category`: `HOTEL`, `RESTAURANT`, or `ATTRACTION`
- `location`: matches the city or address, case-insensitively

Examples:

```text
GET /api/places
GET /api/places?category=RESTAURANT
GET /api/places?location=Kampala
GET /api/places?category=ATTRACTION&location=Kampala
```

## Project structure

```text
src/main/java/com/smartcity/guide/
  config/       Spring Security configuration
  controller/   Thymeleaf pages and REST API
  model/        JPA entities and category enum
  repository/   Hibernate-backed repositories
  service/      User lookup and registration
src/main/resources/
  templates/    Thymeleaf views
  static/       CSS
```

## Notes

- Hibernate creates and updates tables locally with `spring.jpa.hibernate.ddl-auto=update`. The default H2 database persists between restarts under `data/`; that folder is excluded from Git.
- For MySQL, configure `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` and activate the `mysql` profile. No secrets are stored in the project.
