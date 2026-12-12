#!/usr/bin/env bash

ACCOUNT=acc-1
BASE=http://localhost:9991/accounts/$ACCOUNT

echo "--- append the book's exact 5 events ---"
curl -s --request POST $BASE/events --header 'Content-Type: application/json' \
  --data '{"eventType":"AccountOpened","amount":100000}' ; echo
curl -s --request POST $BASE/events --header 'Content-Type: application/json' \
  --data '{"eventType":"LaptopPurchased","amount":-20000}' ; echo
curl -s --request POST $BASE/events --header 'Content-Type: application/json' \
  --data '{"eventType":"ATMWithdrawal","amount":-20000}' ; echo
curl -s --request POST $BASE/events --header 'Content-Type: application/json' \
  --data '{"eventType":"SalaryReceived","amount":30000}' ; echo
curl -s --request POST $BASE/events --header 'Content-Type: application/json' \
  --data '{"eventType":"RentPaid","amount":-40000}' ; echo

echo
echo "--- full event history (events are the source of truth) ---"
curl -s $BASE/events ; echo

echo
echo "--- balance via full replay (naive path, should be 50000) ---"
curl -s $BASE/balance ; echo

echo
echo "--- balance via snapshot + partial replay (fast path, should also be 50000) ---"
curl -s $BASE/balance-fast ; echo

echo
echo "--- snapshots saved for this account (proof a snapshot was created after event #3) ---"
curl -s $BASE/snapshots ; echo
