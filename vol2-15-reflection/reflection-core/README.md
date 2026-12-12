# Reflection Core

The service loads a class by name, selects its constructor, creates an object, writes a private field after access approval, invokes a method, and returns declared versus public members. An invalid field name returns HTTP 400.

Run `mvn spring-boot:run`, then `./curl.sh`.
