# MethodHandle and VarHandle

The endpoint performs the same setter operation directly, through a cached `Method`, and through a pre-resolved `MethodHandle`; a `VarHandle` then reads and writes the field.

Run `mvn spring-boot:run`, then `./curl.sh`.
