#!/usr/bin/env bash
set -e

COOKIE_JAR=$(mktemp)
trap 'rm -f "$COOKIE_JAR"' EXIT

echo "=== (a) GET /api/profile with no session -- expect 401/403 ==="
curl -s -o /dev/null -w 'HTTP %{http_code}\n' http://localhost:9997/api/profile

echo
echo "=== (b) POST /auth/login, saving the session cookie -- expect 200 ==="
curl -s -c "$COOKIE_JAR" -w '\nHTTP %{http_code}\n' -X POST http://localhost:9997/auth/login \
  --header 'Content-Type: application/json' \
  --data '{"username":"bob","password":"bob123"}'

echo
echo "=== cookie jar contents ==="
cat "$COOKIE_JAR"

echo
echo "=== (c) GET /api/profile WITH the session cookie -- expect 200 + username ==="
curl -s -b "$COOKIE_JAR" -w '\nHTTP %{http_code}\n' http://localhost:9997/api/profile

echo
echo "=== (d) POST /auth/logout WITH the session cookie -- expect 200 ==="
curl -s -b "$COOKIE_JAR" -c "$COOKIE_JAR" -w '\nHTTP %{http_code}\n' -X POST http://localhost:9997/auth/logout

echo
echo "=== (e) GET /api/profile again WITH the SAME (now-invalidated) cookie -- expect 401/403 ==="
curl -s -b "$COOKIE_JAR" -w '\nHTTP %{http_code}\n' http://localhost:9997/api/profile
