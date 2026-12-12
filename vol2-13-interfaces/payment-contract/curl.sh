#!/usr/bin/env bash
curl --request POST 'http://localhost:9301/api/payments/upi?amount=125'
curl --request POST 'http://localhost:9301/api/payments/crypto?amount=125'
curl --request POST 'http://localhost:9301/api/payments/card?amount=-1'
