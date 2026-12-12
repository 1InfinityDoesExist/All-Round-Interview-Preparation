# Auto Configuration

`GreetingAutoConfiguration` mirrors the pattern Spring Boot's own starters use internally
(book Topic 7): `enthusiasticGreetingStyle()` is only registered when
`app.greeting.enthusiastic=true` is set (`@ConditionalOnProperty`), and `defaultGreetingStyle()`
backs off automatically the moment any other `GreetingStyle` bean already exists
(`@ConditionalOnMissingBean`) -- the exact escape hatch that lets an application always override
an auto-configured default just by declaring its own bean.

`NotificationProperties` demonstrates the other half of the same topic pair: a
`@ConfigurationProperties(prefix = "app.notification")`-bound, `@Validated` settings class
(book Topic 9), picked up automatically via `@ConfigurationPropertiesScan` on the application
class -- no manual `@EnableConfigurationProperties` registration required.

`GET /config-demo?name=...` returns both the conditionally-configured bean's output and the
bound configuration values in one response, so you can see the effect of each mechanism side
by side.

This module ships `application.properties`:

```properties
app.greeting.enthusiastic=true
app.notification.from-address=noreply@codivora.education
app.notification.retry-attempts=5
```

The exact same configuration expressed as `application.yml` (functionally identical --
relaxed binding maps `from-address` to `fromAddress` either way):

```yaml
app:
  greeting:
    enthusiastic: true
  notification:
    from-address: noreply@codivora.education
    retry-attempts: 5
```

Set `app.greeting.enthusiastic=false` (or delete the line) and restart to see
`defaultGreetingStyle()` take over instead -- `activeGreetingStyle` in the response flips from
`enthusiastic` to `plain` with no code change at all.

Run:

```bash
mvn spring-boot:run
```
