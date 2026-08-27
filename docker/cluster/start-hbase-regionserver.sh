#!/usr/bin/env bash
set -euo pipefail
until (echo > /dev/tcp/hbase-master/16000) >/dev/null 2>&1; do sleep 2; done
exec hbase regionserver start
