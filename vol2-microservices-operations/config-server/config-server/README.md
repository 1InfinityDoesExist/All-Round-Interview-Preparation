# Config Server (Native Profile)

A real Spring Cloud Config Server (`@EnableConfigServer`) backed by the **native** profile (`spring.cloud.config.server.native.search-locations=classpath:/config`), reading `src/main/resources/config/config-client.properties` bundled inside its own jar. No external Git repository needed -- fully self-contained.

Run:

```bash
mvn spring-boot:run
```

`GET /config-client/default` returns the merged configuration for an application named `config-client` in the `default` profile.
