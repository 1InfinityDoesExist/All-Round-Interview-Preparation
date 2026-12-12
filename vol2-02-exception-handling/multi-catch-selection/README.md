# Multi-Catch Selection

Modes throw FileNotFoundException, IOException, SQLException, or nothing. Specific handlers precede general handlers, while unrelated IOException and SQLException share a multi-catch body.

Run `mvn spring-boot:run`, then `./curl.sh`.
