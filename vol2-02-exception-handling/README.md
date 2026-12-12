# Exception Handling

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `exception-hierarchy` | 9711 | Checked, unchecked, and successful recovery paths |
| `resource-suppression` | 9712 | Reverse close order and suppressed close failures |
| `exception-chaining` | 9713 | Layer translation with and without the original cause |
| `finally-semantics` | 9714 | Finally execution, return override, and exception masking |
| `checked-streams` | 9715 | Checked I/O wrapped for stream pipelines with cause preservation |
| `rest-exception-contract` | 9716 | Typed domain exception mapped once without exposing a stack trace |
| `exception-cost` | 9717 | Normal exception stack capture versus a trace-disabled signal |
| `multi-catch-selection` | 9718 | Specific handler selection and sibling multi-catch |

Build with `mvn clean verify`. Each application has a README and executable curl script.
