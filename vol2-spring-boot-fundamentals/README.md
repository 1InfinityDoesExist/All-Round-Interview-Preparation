# Spring Boot Fundamentals

Runnable companion code for Chapter 1 ("Spring Boot Fundamentals") of *The Backend Engineer's
Field Guide, Vol. 2*. The chapter's 20 topics are grouped into 6 cohesive, non-redundant demo
modules rather than one tiny module per topic -- some topics are purely conceptual and have no
standalone runnable demo of their own; they stay PDF-only (see the table below).

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `beans-and-ioc` | 9931 | Topic 5 (Spring Beans & IoC) -- singleton, prototype, and request-scoped beans; an endpoint proving singleton returns the same instance across calls while prototype returns a new one every time |
| `dependency-injection` | 9932 | Topic 6 (Dependency Injection) -- the same service implemented three ways (constructor, setter, field injection), with constructor injection as the documented recommended default |
| `auto-configuration` | 9933 | Topic 7 (Auto Configuration) + Topic 9 (application.properties/yml) -- a custom `@Configuration` class using `@ConditionalOnProperty`/`@ConditionalOnMissingBean`, plus a `@ConfigurationProperties`-bound settings class |
| `rest-crud-api` | 9934 | Topics 11-18 (REST APIs, Controllers, Services, Repository Layer, JPA & Hibernate, Entity Relationships, Validation, Exception Handling) -- the flagship module: a full CRUD `Book`/`Author` API with a `@ManyToOne`/`@OneToMany` relationship, bean validation, and a global `@RestControllerAdvice` exception handler |
| `config-and-actuator` | 9935 | Topic 20 (Actuator) -- `/actuator/health`, `/actuator/info`, `/actuator/metrics` exposed via an explicit allow-list (deliberately not `*`), plus a custom `/actuator/info` contributor bean |
| `structured-logging` | 9936 | Topic 19 (Logging) -- SLF4J at `INFO`/`DEBUG`/`WARN`/`ERROR` across a small request-handling flow, using parameterized logging throughout |

## Topics left PDF-only (no standalone runnable demo)

Topics 1-4, 8, and 10 are conceptual -- they describe what Spring Boot *is*, how it's structured,
and how it starts up, rather than a discrete piece of behavior a small standalone module could
demonstrate on its own. Each already gets a "Complete Java Code Example" in the chapter text
itself, and their content also surfaces indirectly across every module above (every module here
*is* a Spring Boot project with the structure Topic 3 describes, gets there via the startup flow
Topic 10 describes, and depends on starters as Topic 8 describes):

| Topic | Title | Why it stays PDF-only |
| --- | --- | --- |
| 1 | What Is Spring Boot? | Definitional/conceptual -- no isolated runtime behavior to demo |
| 2 | Spring Boot Architecture | Describes the layered request pipeline every module here already runs through end-to-end; not a separate demo of its own |
| 3 | Spring Boot Project Structure | A folder-layout convention, illustrated by every module's `src/main/java/...` tree |
| 4 | Maven vs Gradle | A build-tool comparison; this whole repository is itself the Maven answer |
| 8 | Spring Boot Starters | Illustrated by every module's `pom.xml`; not a runtime behavior of its own |
| 10 | Application Startup Flow | Illustrated by every module's console output on `mvn spring-boot:run`; not a separate demo |

## Running everything

Build the whole reactor:

```bash
mvn clean verify
```

Run any individual module:

```bash
cd <module> && mvn spring-boot:run
```

Each module has its own `README.md` and a runnable `curl.sh` with example requests. All six
were started with `mvn spring-boot:run` and exercised end-to-end against their `curl.sh`
scripts during development -- see each module's README for what to expect back.
