# Class File Inspector

The header endpoint reads this application's real compiled class bytes and decodes the magic number and version. The invalid endpoint corrupts a copied magic number and asks an isolated class loader to define it, demonstrating JVM rejection without modifying the real class.

Run:

```bash
mvn spring-boot:run
```
