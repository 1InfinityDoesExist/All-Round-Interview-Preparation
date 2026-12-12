# Dynamic Proxy

`Proxy.newProxyInstance` creates an interface implementation at runtime. Its invocation handler records begin/commit for success and begin/rollback for a failing target call.

Run `mvn spring-boot:run`, then `./curl.sh`.
