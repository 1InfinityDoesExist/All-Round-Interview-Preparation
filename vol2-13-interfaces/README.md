# Interfaces

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `payment-contract` | 9301 | Swappable implementations behind one interface |
| `modern-logger` | 9302 | Abstract, default, static, private, and private-static interface methods |
| `default-resolution` | 9303 | Class-wins, most-specific, and explicit diamond resolution |
| `functional-interface` | 9304 | SAM counting, Object-method exclusion, and lambdas |
| `marker-interface` | 9305 | Empty type marker read with `instanceof` |
| `sealed-interface` | 9306 | Closed implementer set and exhaustive pattern switch |

Build all with `mvn clean verify`. Each module has a README and executable curl script.
