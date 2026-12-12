#!/usr/bin/env bash

# Requires eureka-client to also be running and have had ~15-30s to register.
curl http://localhost:9961/eureka/apps -H "Accept: application/json"
