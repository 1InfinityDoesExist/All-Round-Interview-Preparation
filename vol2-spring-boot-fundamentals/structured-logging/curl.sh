#!/usr/bin/env bash

echo "Known user -> INFO + DEBUG log lines:"
curl http://localhost:9936/users/1
echo

echo "Unknown user -> INFO + WARN log lines, then a 404:"
curl http://localhost:9936/users/99
echo

echo "Create a new user -> INFO log line:"
curl --request POST http://localhost:9936/users \
  --header 'Content-Type: application/json' \
  --data '{"id":3,"name":"Grace Hopper"}'
echo

echo "Create a duplicate user -> ERROR log line (with stack trace), then a 409:"
curl --request POST http://localhost:9936/users \
  --header 'Content-Type: application/json' \
  --data '{"id":1,"name":"Someone Else"}'
echo

echo "Now check the application's console/log output -- you should see one INFO+DEBUG pair,"
echo "one INFO+WARN pair, one INFO line, and one ERROR line with a full stack trace, in order."
