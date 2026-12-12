#!/usr/bin/env bash
curl --request POST http://localhost:9306/api/shapes --header 'Content-Type: application/json' --data '{"type":"triangle","first":4,"second":3}'
curl --request POST http://localhost:9306/api/shapes --header 'Content-Type: application/json' --data '{"type":"hexagon","first":4,"second":3}'
