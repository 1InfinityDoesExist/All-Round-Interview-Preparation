# Collections Framework

| Project | Port | Demonstrates |
| --- | ---: | --- |
| `list-behavior` | 9701 | ArrayList behavior, interface-first design, removal overloads, fixed-size lists, views, and immutable copies |
| `hash-map-keys` | 9702 | Hash/equals lookup, collisions, null rules, and mutable-key failure |
| `iteration-safety` | 9703 | ConcurrentModificationException, Iterator.remove, and removeIf |
| `ordered-maps` | 9704 | TreeMap navigation and access-order LinkedHashMap LRU |
| `deque-priority-queue` | 9705 | ArrayDeque stack/queue operations and PriorityQueue poll order |
| `concurrent-collections` | 9706 | Atomic ConcurrentHashMap updates, snapshot iteration, and BlockingQueue backpressure |
| `enum-collections` | 9707 | Compact EnumMap and EnumSet state modeling |
| `iterable-list-iterator` | 9708 | Custom Iterable plus bidirectional ListIterator edits |

Build everything with `mvn clean verify`. Each module has its own README and executable `curl.sh`.
