#!/usr/bin/env bash

curl http://localhost:8901/api/memory/snapshot

curl http://localhost:8901/api/memory/regions/heap

curl http://localhost:8901/api/memory/regions/metaspace

curl http://localhost:8901/api/memory/regions/unknown
