# 使用 Docker 搭建完整大数据集群

本教程在一台计算机上使用多个容器模拟完整分布式集群，包含 Hadoop、ZooKeeper、HBase、Hive 和 Spark。物理多机部署仍参见[集群搭建实验报告](./ClusterNote.md)。

## 前置条件

- 已安装并启动 Docker；
- 已安装 Docker Compose；
- 建议至少提供 12 GB 可用内存；
- 建议至少预留 15 GB 磁盘空间；
- 已获取本项目代码。

> [!warning]
> 完整集群使用的端口与实验二、实验三的独立集群相同。启动前必须先停止其他 Hadoop 和 HBase Compose 项目。

## 一、集群结构

Docker Compose 文件位于：

```text
docker/cluster/compose.yaml
```

集群包含：

| 组件 | 容器 | 数量 |
| --- | --- | ---: |
| Hadoop Master | NameNode、ResourceManager | 1 |
| Hadoop Worker | DataNode、NodeManager | 3 |
| ZooKeeper | 仲裁节点 | 3 |
| HBase Master | HMaster | 1 |
| HBase RegionServer | HRegionServer | 3 |
| Hive | HiveServer2 | 1 |
| Spark Master | Standalone Master | 1 |
| Spark Worker | Standalone Worker | 2 |

Docker 版本模拟了四台 Hadoop 主机：一个 Master 和三个 Worker。每个 Worker 容器同时运行 DataNode 与 NodeManager。

## 二、停止独立实验集群

在项目根目录执行：

```bash
docker compose -f docker/hbase/compose.yaml down
docker compose -f docker/hadoop/compose.yaml down
```

这只删除容器和网络，不会删除 `docker/hadoop/data/`、`docker/hbase/data/` 中的持久化数据。

## 三、启动完整集群

```bash
cd docker/cluster
docker compose up -d --build
```

首次启动需要下载 Hive、Spark 和 ZooKeeper 镜像，并构建 Hadoop、HBase 镜像，耗时取决于网络和磁盘速度。

查看容器：

```bash
docker compose ps
```

查看所有服务日志：

```bash
docker compose logs -f
```

按 `Ctrl+C` 只会退出日志查看，不会停止容器。

## 四、验证 Hadoop

检查 HDFS：

```bash
docker exec cluster-master hdfs dfsadmin -report
```

正常情况下应看到：

```text
Live datanodes (3)
```

检查 YARN：

```bash
docker exec cluster-master yarn node -list
```

应看到三个状态为 `RUNNING` 的 NodeManager。

执行 HDFS 基础测试：

```bash
docker exec cluster-master bash -lc '
  printf "Docker cluster test\n" > /tmp/cluster-test.txt
  hdfs dfs -mkdir -p /cluster-test
  hdfs dfs -put -f /tmp/cluster-test.txt /cluster-test/
  hdfs dfs -cat /cluster-test/cluster-test.txt
'
```

## 五、验证 ZooKeeper

分别查看三个节点状态：

```bash
docker exec cluster-zk1 zkServer.sh status
docker exec cluster-zk2 zkServer.sh status
docker exec cluster-zk3 zkServer.sh status
```

正常情况下会有一个 `leader` 和两个 `follower`。

## 六、验证 HBase

HBase 首次初始化通常需要几十秒。进入 HBase Shell：

```bash
docker exec -it cluster-hbase-master hbase shell
```

执行：

```ruby
status
create 'cluster_test', 'cf'
put 'cluster_test', 'row1', 'cf:name', 'Docker'
scan 'cluster_test'
```

`status` 应显示一个活动 Master 和三个 RegionServer。

清理并退出：

```ruby
disable 'cluster_test'
drop 'cluster_test'
exit
```

## 七、验证 Hive

Hive 使用 HiveServer2，并将仓库目录保存到 HDFS。为降低单机模拟集群的资源占用，Hive 查询使用本地 MapReduce 执行引擎；HDFS、YARN 和其他集群服务仍独立运行。

```text
/user/hive/warehouse
```

进入 Beeline：

```bash
docker exec -it cluster-hive beeline \
  -u 'jdbc:hive2://localhost:10000/default'
```

执行：

```sql
CREATE TABLE cluster_test (id INT, name STRING);
INSERT INTO cluster_test VALUES (1, 'Hadoop'), (2, 'Hive');
SELECT * FROM cluster_test;
DROP TABLE cluster_test;
```

退出：

```text
!quit
```

## 八、验证 Spark

查看 Spark 集群页面：`http://localhost:8080`。

页面中应显示两个 Worker。也可以查看日志：

```bash
docker compose logs spark-master spark-worker1 spark-worker2
```

提交 Spark 自带的计算圆周率示例：

```bash
docker exec cluster-spark-master \
  /opt/spark/bin/spark-submit \
  --master spark://spark-master:7077 \
  --executor-memory 512m \
  --class org.apache.spark.examples.SparkPi \
  /opt/spark/examples/jars/spark-examples_2.13-4.2.0.jar \
  10
```

输出中出现近似以下内容表示成功：

```text
Pi is roughly 3.14
```

## 九、管理页面

| 服务 | 地址 |
| --- | --- |
| Hadoop NameNode | `http://localhost:9870` |
| YARN ResourceManager | `http://localhost:8088` |
| HBase Master | `http://localhost:16010` |
| HiveServer2 Web | `http://localhost:10002` |
| Spark Master | `http://localhost:8080` |
| Worker1 DataNode | `http://localhost:9864` |
| Worker2 DataNode | `http://localhost:9865` |
| Worker3 DataNode | `http://localhost:9866` |

## 十、停止和清理

停止服务但保留容器：

```bash
cd docker/cluster
docker compose stop
```

再次启动：

```bash
docker compose start
```

删除容器和网络：

```bash
docker compose down
```

同时删除所有集群数据：

```bash
docker compose down
sudo rm -rf data
```

> [!danger]
> 删除 `docker/cluster/data/` 会永久清除 HDFS、ZooKeeper 和 Hive 数据，执行前请确认不需要保留实验结果。
