# Transactional Annotation Proxy

A JDK proxy reads `@TransactionalAction` from implementation methods and adds begin/commit/rollback events. A self-invoked annotated method bypasses the proxy, demonstrating the classic proxy caveat.

Run `mvn spring-boot:run`, then `./curl.sh`.
