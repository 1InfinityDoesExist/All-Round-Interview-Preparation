# Generics

Seven independent Spring Boot applications cover the executable material from the Generics PDF.

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `generic-box-pair` | 9101 | Generic classes, diamond inference, and a generic factory |
| `bounded-methods` | 9102 | Generic method inference and recursive comparable bound |
| `pecs-stack` | 9103 | Producer Extends, Consumer Super, wildcard capture |
| `erasure-inspector` | 9104 | Runtime erasure and generic signature metadata |
| `bridge-methods` | 9105 | Synthetic bridge generation and delegated runtime cast |
| `runtime-safety` | 9106 | Raw types, array covariance, and heap pollution failures |
| `type-token` | 9107 | Recovering a parameterized type through superclass metadata |

Build all modules:

```bash
mvn clean verify
```

Run one:

```bash
cd pecs-stack
mvn spring-boot:run
```

Every module includes a README and executable `curl.sh`.
