#!/usr/bin/env bash

curl --request POST http://localhost:8905/api/gc-logs/parse \
  --header 'Content-Type: application/json' \
  --data '{"line":"[0.756s][info][gc] GC(3) Pause Young (Normal) (G1 Evacuation Pause) 24M->5M(256M)"}'

curl --request POST http://localhost:8905/api/gc-logs/parse \
  --header 'Content-Type: application/json' \
  --data '{"line":"[1.125s][info][gc] GC(4) Pause Full (System.gc()) 128M->32M(256M) 18.25ms"}'

curl --request POST http://localhost:8905/api/gc-logs/parse \
  --header 'Content-Type: application/json' \
  --data '{"line":"not a gc log line"}'
