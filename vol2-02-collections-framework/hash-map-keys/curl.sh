#!/usr/bin/env bash

curl --request POST 'http://localhost:9702/api/hash-map-keys?mode=immutable'

curl --request POST 'http://localhost:9702/api/hash-map-keys?mode=mutable'

curl --request POST 'http://localhost:9702/api/hash-map-keys?mode=unknown'
