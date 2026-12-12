# Sealed Interface

`Shape` permits only three record implementations. The area calculation is an exhaustive pattern switch with no default, and reflection exposes the permitted subtype list.

Run `mvn spring-boot:run`, then `./curl.sh`.
