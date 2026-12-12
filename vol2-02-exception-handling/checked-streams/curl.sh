#!/usr/bin/env bash

curl 'http://localhost:9715/api/checked-streams?mode=success'
curl 'http://localhost:9715/api/checked-streams?mode=failure'
