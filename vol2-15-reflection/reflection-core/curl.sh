#!/usr/bin/env bash
curl --request POST 'http://localhost:9501/api/reflection/inspect?field=name'
curl --request POST 'http://localhost:9501/api/reflection/inspect?field=missing'
