#!/usr/bin/env bash
set -euo pipefail

hdfs namenode &
namenode_pid=$!

until (echo > /dev/tcp/master/8020) >/dev/null 2>&1; do sleep 1; done
yarn resourcemanager &
resourcemanager_pid=$!

# 等待 DataNode 上线、NameNode 退出安全模式后再初始化公共目录。
until hdfs dfsadmin -safemode get 2>/dev/null | grep -q 'OFF'; do sleep 2; done
hdfs dfs -mkdir -p /tmp /user/hive/warehouse
hdfs dfs -chmod 1777 /tmp /user/hive /user/hive/warehouse

trap 'kill "$namenode_pid" "$resourcemanager_pid" 2>/dev/null || true' TERM INT
wait -n "$namenode_pid" "$resourcemanager_pid"
