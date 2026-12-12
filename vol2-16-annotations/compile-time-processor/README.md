# Compile-Time Annotation Processor

`builder-processor` defines a SOURCE-retained annotation and a JSR-269 processor. During compilation, it generates `GreetingSpecGenerated`. `processor-app` directly calls that generated class from a Spring service, proving the generated source is part of the application build.

Build and run:

```bash
mvn clean verify
java -jar processor-app/target/processor-app-1.0.0.jar
```

The generated source is available under `processor-app/target/generated-sources/annotations`.

Run `./curl.sh` after the application starts.
