# BIT235 Assessment 2 Part B — Wiki Content Management and Admin Console

A Spring Boot MVC wiki-style web application built with Thymeleaf. Visitors can
read articles and categories; logged-in administrators can perform CRUD
operations on articles, categories and accounts.

## Technology stack

- Java 17 / Spring Boot 4.2 (Spring MVC)
- Thymeleaf templates (shared header / footer fragments)
- Layered design: Controller → Service → Repository
- In-memory storage (ArrayList / HashMap) — no external database required
- BCrypt password hashing; login state kept in the HttpSession
- HTML + JavaScript input validation; JUnit 5 unit tests

## How to run

1. Make sure JDK 17 or newer is installed (`java -version`).
2. Open a terminal in this folder (`wikiapp`).
3. Start the application with the bundled Maven wrapper:

   - Windows: `mvnw.cmd spring-boot:run`
   - macOS / Linux: `./mvnw spring-boot:run`

4. Open <http://localhost:8080> in the browser.

## Test accounts

| Username | Password | Role   | Description                          |
|----------|-----------|--------|--------------------------------------|
| `admin`  | `123456`  | ADMIN  | Built-in administrator               |
| `richard`| `123456`  | USER   | Regular reader (public viewing only)  |
| `1`      | `1`       | ADMIN  | Required test record (hashed password) |

## Running the tests

```
mvnw.cmd test
```

Tests cover login success/failure, password hashing, article validation and
category validation.

## Project structure

```
src/main/java/com/bit235/wikiapp
├── config        # Session interceptor, MVC and password encoder configuration
├── controller    # Login, public home/articles/categories, admin console
├── model         # Admin, Article, Category entities
├── repository    # In-memory repositories
└── service       # Auth, Article and Category business logic
src/main/resources
├── static/css    # External stylesheet
├── static/js     # Client-side validation script
├── static/images # Logo image
└── templates     # Thymeleaf views (fragments, public pages, admin pages)
```

## Web master

Liyuqing — Student ID: S1580487
