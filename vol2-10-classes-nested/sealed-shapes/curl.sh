#!/usr/bin/env bash

curl --request POST http://localhost:9001/api/shapes/area \
  --header 'Content-Type: application/json' \
  --data '{"type":"circle","firstDimension":2}'

curl --request POST http://localhost:9001/api/shapes/area \
  --header 'Content-Type: application/json' \
  --data '{"type":"rectangle","firstDimension":3,"secondDimension":4}'

curl --request POST http://localhost:9001/api/shapes/area \
  --header 'Content-Type: application/json' \
  --data '{"type":"circle","firstDimension":-1}'

curl --request POST http://localhost:9001/api/shapes/area \
  --header 'Content-Type: application/json' \
  --data '{"type":"hexagon","firstDimension":2}'
