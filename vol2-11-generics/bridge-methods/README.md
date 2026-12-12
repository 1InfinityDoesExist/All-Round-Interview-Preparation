# Bridge Methods

`StringSetter` implements `Setter<String>`. Reflection exposes both the authored `set(String)` method and javac's synthetic bridge `set(Object)`. A raw invocation with an integer reaches the bridge and fails at its generated cast.

Run:

```bash
mvn spring-boot:run
```

Use `./curl.sh`.
