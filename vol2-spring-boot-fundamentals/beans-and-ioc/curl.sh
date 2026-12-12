#!/usr/bin/env bash

echo "First call:"
curl http://localhost:9931/scopes
echo
echo "Second call (singletonInstanceId should match, prototypeInstanceId should differ):"
curl http://localhost:9931/scopes
echo
