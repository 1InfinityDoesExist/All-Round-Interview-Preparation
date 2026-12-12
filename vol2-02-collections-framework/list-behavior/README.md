# List Behavior

The endpoint executes the PDF's list traps: `remove(2)` removes an index, `remove(Integer.valueOf(2))` removes a value, `Arrays.asList` rejects size changes, an unmodifiable view reflects backing-list changes, and `List.copyOf` does not.

Run `mvn spring-boot:run`, then `./curl.sh`.
