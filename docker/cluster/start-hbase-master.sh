#!/usr/bin/env bash
set -euo pipefail
until (echo > /dev/tcp/master/8020) >/dev/null 2>&1; do sleep 2; done
until (echo > /dev/tcp/zk1/2181) >/dev/null 2>&1; do sleep 2; done
exec hbase master start
