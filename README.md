# SmartTrack Lite

A simplified student placement and recruitment portal built with Java 21, Spring MVC, JSP, JDBC and MySQL.

## Features
- Student and recruiter registration with BCrypt password hashing
- Role-based login and dashboards for students, recruiters and admins
- Recruiters can publish job openings
- Students can browse jobs and apply
- Students can track application status
- Recruiters can shortlist, reject or select applicants
- Admin dashboard with basic totals

## Technology
Java 21 · Spring MVC 5 · JSP/JSTL · JDBC · MySQL · Maven · Tomcat 9

No JPA, Hibernate, microservices, React or AI matching is used.

## Setup
1. Install JDK 21, Maven, MySQL Server and Tomcat 9.
2. Run `database.sql` in MySQL Workbench.
3. Copy `src/main/resources/db.properties.example` to `src/main/resources/db.properties`.
4. Update database username and password in `db.properties`.
5. Build with `mvn clean package`.
6. Deploy `target/SmartTrackLite.war` to Tomcat 9.
7. Open `http://localhost:8080/SmartTrackLite/`.

## Admin account
Register a normal account, then promote it manually in MySQL:
```sql
USE smarttrack_lite;
UPDATE users SET role='ADMIN' WHERE email='your-email@example.com';
```

## Project structure
- controller: Spring MVC request handling
- model: simple Java model classes
- dao: JDBC database operations
- DBConnection.java: database connection
- WEB-INF/views: JSP pages
- database.sql: database schema

## Current scope
This is a learning-project MVP. Resume uploads, interview scheduling, email notifications, detailed student profile editing and advanced analytics are intentionally excluded. Before production use, add CSRF protection, stronger validation, secure session settings and robust authorization checks on every endpoint.
