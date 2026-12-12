# Mini DI Container

The container reads a runtime `@Inject` constructor, resolves parameter types recursively, invokes constructors, caches singletons, and rejects a type with no injectable or no-argument constructor.

Run `mvn spring-boot:run`, then `./curl.sh`.
