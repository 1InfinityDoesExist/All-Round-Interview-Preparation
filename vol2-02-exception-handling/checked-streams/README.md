# Checked Exceptions in Streams

The endpoint maps simulated file names through a stream. Success returns content; failure wraps IOException in UncheckedIOException while preserving the checked cause.

Run `mvn spring-boot:run`, then `./curl.sh`.
