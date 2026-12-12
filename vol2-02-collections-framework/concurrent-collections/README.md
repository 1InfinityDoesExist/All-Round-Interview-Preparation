# Concurrent Collections

The endpoint performs concurrent atomic counter creation with `computeIfAbsent`, demonstrates CopyOnWriteArrayList snapshot iteration, and uses a one-slot BlockingQueue to show producer-consumer backpressure.

Run `mvn spring-boot:run`, then `./curl.sh`.
