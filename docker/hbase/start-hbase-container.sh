#!/usr/bin/env bash
set -euo pipefail

printf '等待 ZooKeeper...\n'
until (echo > /dev/tcp/zookeeper/2181) >/dev/null 2>&1; do sleep 2; done

printf '等待 HDFS NameNode...\n'
until (echo > /dev/tcp/namenode/8020) >/dev/null 2>&1; do sleep 2; done

hdfs dfs -mkdir -p hdfs://namenode:8020/hbase
hbase-daemon.sh start master
hbase-daemon.sh start regionserver

printf 'HBase Master 和 RegionServer 已启动。\n'
exec tail -F /opt/hbase/logs/*
