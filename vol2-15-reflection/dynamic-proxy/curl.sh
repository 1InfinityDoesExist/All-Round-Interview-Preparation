#!/usr/bin/env bash
curl --request POST 'http://localhost:9502/api/proxies/orders?orderId=A-1'
curl --request POST 'http://localhost:9502/api/proxies/orders?orderId=fail'
