#!/usr/bin/env bash

echo "-- through the gateway (port 9971) --"
curl http://localhost:9971/api/users/7
echo
echo "-- directly against the backend (port 9972), for comparison -- should match --"
curl http://localhost:9972/api/users/7
