# Immutable Team

The same source list is passed to a broken final class and a correctly immutable final class. The service mutates the input and returned collections, making both leaks and the defensive-copy fix visible.

Run `mvn spring-boot:run`, then `./curl.sh`.
