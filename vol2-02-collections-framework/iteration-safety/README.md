# Iteration Safety

The three modes execute unsafe collection mutation, iterator-owned removal, and `removeIf`. The unsafe mode captures the fail-fast exception so the response can compare all outcomes.

Run `mvn spring-boot:run`, then `./curl.sh`.
