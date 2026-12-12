#!/usr/bin/env bash

# Requires a local Redis server on localhost:6379 -- see README.md.
echo "-- first call: DB miss, populates cache --"
curl -s http://localhost:9974/users/1; echo
echo "-- second call: should be a Redis cache hit (db-hits stays at 1) --"
curl -s http://localhost:9974/users/1; echo
curl -s http://localhost:9974/users/1/db-hits; echo
echo "-- rate limiter (allows 5 requests per minute per client) --"
for i in 1 2 3 4 5 6; do curl -s http://localhost:9974/rate-limit/demo-client; echo; done
