#!/usr/bin/env bash

curl http://localhost:8903/api/cleanup/try-with-resources

curl http://localhost:8903/api/cleanup/cleaner-safety-net

curl --request POST http://localhost:8903/api/cleanup/use-after-close
