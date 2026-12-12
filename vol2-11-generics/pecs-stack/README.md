# PECS Stack

`GenericStack<E>.pushAll(Collection<? extends E>)` reads from a producer, while `popAll(Collection<? super E>)` writes to a consumer. The service also swaps a `List<?>` through a private capture helper.

Run:

```bash
mvn spring-boot:run
```

`curl.sh` contains valid mixed-number flow and an empty-input error.
