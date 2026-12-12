# Repeatable and Inherited

The endpoint proves that `@Inherited` travels down a class `extends` chain but not through `implements`, while `getAnnotationsByType` returns both repeatable schedules on one method.

Run `mvn spring-boot:run`, then `./curl.sh`.
