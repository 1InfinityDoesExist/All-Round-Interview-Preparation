#!/usr/bin/env bash

# Requires a local Kafka broker on localhost:9092 -- see README.md.
curl --request POST http://localhost:9973/orders/42
