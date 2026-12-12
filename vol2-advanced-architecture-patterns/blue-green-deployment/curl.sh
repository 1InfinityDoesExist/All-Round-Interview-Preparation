#!/usr/bin/env bash

echo "--- Blue is live at startup: version 1.0 answers ---"
curl http://localhost:9983/service
echo

echo "--- cut traffic over to Green (no restart) ---"
curl --request POST http://localhost:9983/admin/switch/green
echo

echo "--- same URL, now version 2.0 answers ---"
curl http://localhost:9983/service
echo

echo "--- roll back to Blue instantly (also no restart) ---"
curl --request POST http://localhost:9983/admin/switch/blue
echo

echo "--- version 1.0 answers again, proving instant rollback ---"
curl http://localhost:9983/service
echo
