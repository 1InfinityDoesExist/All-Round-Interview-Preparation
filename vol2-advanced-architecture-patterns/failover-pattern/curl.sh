#!/usr/bin/env bash

echo "--- primary is healthy: main endpoint is served by the primary ---"
curl http://localhost:9981/service
echo

echo "--- simulate the primary going down ---"
curl --request POST http://localhost:9981/admin/simulate-failure/true
echo

echo "--- same endpoint, same URL: now served by the secondary (watch the app log for the [failover] line) ---"
curl http://localhost:9981/service
echo

echo "--- recover the primary (fail back) ---"
curl --request POST http://localhost:9981/admin/simulate-failure/false
echo

echo "--- main endpoint is served by the primary again ---"
curl http://localhost:9981/service
echo
