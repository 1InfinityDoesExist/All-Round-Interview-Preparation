#!/usr/bin/env bash

curl 'http://localhost:9703/api/iteration?mode=unsafe'

curl 'http://localhost:9703/api/iteration?mode=iterator'

curl 'http://localhost:9703/api/iteration?mode=remove-if'

curl 'http://localhost:9703/api/iteration?mode=unknown'
