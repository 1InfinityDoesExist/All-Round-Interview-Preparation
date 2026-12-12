# Config Client

Fetches `greeting.message` from the `config-server` module at startup (`spring.config.import=optional:configserver:http://localhost:9963`) and exposes it via `/greeting`. `@RefreshScope` on the controller means `POST /actuator/refresh` would re-fetch the value without a restart.

Run (after starting `config-server` on port 9963):

```bash
mvn spring-boot:run
```
