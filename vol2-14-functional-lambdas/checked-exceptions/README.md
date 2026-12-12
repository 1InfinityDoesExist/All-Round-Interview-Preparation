# Checked Exceptions

Standard `Function.apply` cannot declare `IOException`. The service demonstrates a custom `IOFunction` and an adapter that catches the checked exception and rethrows `UncheckedIOException`.

Run `mvn spring-boot:run`, then `./curl.sh`.
