#!/usr/bin/env bash
set -euo pipefail

until (echo > /dev/tcp/master/8020) >/dev/null 2>&1; do sleep 2; done
hdfs datanode &
datanode_pid=$!

until (echo > /dev/tcp/master/8032) >/dev/null 2>&1; do sleep 2; done
yarn nodemanager &
nodemanager_pid=$!

trap 'kill "$datanode_pid" "$nodemanager_pid" 2>/dev/null || true' TERM INT
wait -n "$datanode_pid" "$nodemanager_pid"
