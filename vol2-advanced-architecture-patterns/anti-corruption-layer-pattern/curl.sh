#!/usr/bin/env bash

echo "--- PMT-1001: successful payment, translated to a clean, well-typed response ---"
curl http://localhost:9986/payments/PMT-1001
echo
echo "(the raw legacy record behind this was {\"cust_nm\":\"Alice Johnson\",\"amt_cents\":\"14999\",\"stat\":\"Y\"} -- notice the response above has none of those field names, units, or the Y/N code)"
echo

echo "--- PMT-1002: a FAILED payment in the legacy system (stat=N), still comes back as a clean boolean ---"
curl http://localhost:9986/payments/PMT-1002
echo

echo "--- PMT-1003 ---"
curl http://localhost:9986/payments/PMT-1003
echo

echo "--- unknown id: clean domain 404, not a raw legacy exception ---"
curl -w '\nHTTP %{http_code}\n' http://localhost:9986/payments/PMT-9999
echo
