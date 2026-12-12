# Resource Suppression

The success mode closes two resources in reverse order. The failure mode throws from the body and both close methods; the body remains primary and close failures appear in `getSuppressed()`.

Run `mvn spring-boot:run`, then `./curl.sh`.
