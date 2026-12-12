#!/usr/bin/env bash

curl 'http://localhost:8805/records?lower=1&upper=10&name=%20Asha%20'

curl 'http://localhost:8805/records?lower=10&upper=1&name=Asha'
