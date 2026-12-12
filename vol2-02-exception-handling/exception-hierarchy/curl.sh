#!/usr/bin/env bash

curl 'http://localhost:9711/api/exception-hierarchy?mode=success'
curl 'http://localhost:9711/api/exception-hierarchy?mode=checked'
curl 'http://localhost:9711/api/exception-hierarchy?mode=unchecked'
