# Online Student Management System (Spring + Hibernate)

Java-based configuration with Spring (Core, ORM, TX) and Hibernate, using H2 in-memory DB.

## Tech
- Java 11
- Spring 5 (context, orm, tx)
- Hibernate 5
- H2 database
- Maven

## Run
```bash
mvn -q -f pom.xml clean package
mvn -q -f pom.xml exec:java
```

## Features
- Dependency Injection via `AppConfig`
- CRUD for Students and Courses
- Fee payments and refunds with `@Transactional`
- Console menu

## Tables
- students (student_id, name, course_id, balance)
- courses (course_id, course_name, duration)
- payments (payment_id, student_id, amount, date)

## Notes
- H2 in-memory DB resets each run. Replace `dataSource()` with MySQL if needed.


