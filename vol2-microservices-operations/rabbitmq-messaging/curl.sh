#!/usr/bin/env bash

# Requires a local RabbitMQ broker on localhost:5672 -- see README.md.
curl --request POST http://localhost:9975/orders/42
