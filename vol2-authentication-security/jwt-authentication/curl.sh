#!/usr/bin/env bash
set -e

echo "=== (a) GET /api/profile with no token -- expect 401/403 ==="
curl -s -o /dev/null -w 'HTTP %{http_code}\n' http://localhost:9996/api/profile

echo
echo "=== (b) POST /auth/login with valid credentials -- expect 200 + a JWT ==="
LOGIN_RESPONSE=$(curl -s -w '\n%{http_code}' -X POST http://localhost:9996/auth/login \
  --header 'Content-Type: application/json' \
  --data '{"username":"alice","password":"alice123"}')
echo "$LOGIN_RESPONSE"
TOKEN=$(echo "$LOGIN_RESPONSE" | head -n1 | jq -r '.token')

echo
echo "=== (c) GET /api/profile WITH that token -- expect 200 + username ==="
curl -s -w '\nHTTP %{http_code}\n' http://localhost:9996/api/profile \
  --header "Authorization: Bearer $TOKEN"

echo
echo "=== (d) GET /api/profile with a TAMPERED token -- expect 401/403 ==="
TAMPERED="${TOKEN%?}X"
curl -s -w '\nHTTP %{http_code}\n' http://localhost:9996/api/profile \
  --header "Authorization: Bearer $TAMPERED"

echo
echo "=== (d2) GET /api/profile with a malformed (non-JWT) token -- expect 401/403 ==="
curl -s -w '\nHTTP %{http_code}\n' http://localhost:9996/api/profile \
  --header 'Authorization: Bearer not.a.valid.jwt'
