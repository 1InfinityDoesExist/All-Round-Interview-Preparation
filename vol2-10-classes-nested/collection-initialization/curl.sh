#!/usr/bin/env bash

curl http://localhost:9006/api/collections

curl --request POST http://localhost:9006/api/collections/standard/entries/c

curl --request POST http://localhost:9006/api/collections/immutable/entries/c

curl --request POST http://localhost:9006/api/collections/unknown/entries/c
