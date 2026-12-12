# JPA Enrollment

This application implements the PDF's student/course many-to-many relationship. `Student` owns the join table and `Course` mirrors it with `mappedBy`. Delete cascade is intentionally absent because courses are independent shared entities.

Run:

```bash
mvn spring-boot:run
```
