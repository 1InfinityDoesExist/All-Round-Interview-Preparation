#!/usr/bin/env bash

# Requires a local Zipkin collector on localhost:9411 to see the resulting
# trace in the Zipkin UI -- see README.md. The call itself works either way.
curl http://localhost:9976/trace-demo
