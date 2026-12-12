# REST Exception Contract

A typed insufficient-funds exception carries account and shortfall fields. ControllerAdvice maps it to one safe HTTP response with a correlation id and no stack trace.

Run `mvn spring-boot:run`, then `./curl.sh`.
