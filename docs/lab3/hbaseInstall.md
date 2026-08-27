# 使用 Docker 启动 HBase

本项目使用独立的 Docker Compose 配置运行 HBase，并将其接入实验一、实验二使用的 Hadoop HDFS 集群。

完整操作流程参见：[Docker + VS Code 实验](./lab3-docker.md)。

## 前置条件

- 已安装并启动 Docker；
- 已安装 Docker Compose；
- Hadoop 集群能够正常运行。

## 一、启动 Hadoop

在项目根目录执行：

```bash
cd docker/hadoop
docker compose up -d
cd ../..
```

确认 HDFS 至少有一个存活的 DataNode：

```bash
docker exec hadoop-namenode hdfs dfsadmin -report
```

## 二、构建并启动 HBase

```bash
cd docker/hbase
docker compose up -d --build
```

首次构建需要下载约 380 MB 的 HBase 安装包，请耐心等待。

本集群包含：

- ZooKeeper：`hbase-zookeeper:2181`；
- HBase Master：`hbase:16000`；
- HBase RegionServer：`hbase:16020`。

HBase 使用以下 HDFS 地址：

```text
hdfs://namenode:8020/hbase
```

## 三、检查状态

查看容器：

```bash
docker compose ps
```

查看 HBase 日志：

```bash
docker compose logs -f hbase
```

进入 HBase Shell：

```bash
docker exec -it hbase hbase shell
```

执行：

```ruby
status
```

正常情况下应看到一个活动的 Master 和一个 RegionServer。

## 四、基础测试

在 HBase Shell 中执行：

```ruby
create 'mytable', 'cf1'
put 'mytable', 'row1', 'cf1:name', 'Alice'
put 'mytable', 'row2', 'cf1:name', 'Bob'
scan 'mytable'
```

退出 Shell：

```ruby
exit
```

Web 管理页面：

- HBase Master：`http://localhost:16010`
- RegionServer：`http://localhost:16030`

## 五、停止集群

停止 HBase：

```bash
cd docker/hbase
docker compose stop
```

再次启动：

```bash
docker compose start
```

需要删除 HBase 和 ZooKeeper 的容器时：

```bash
docker compose down
```

HBase 数据保存在 HDFS，ZooKeeper 数据保存在 `docker/hbase/data/`。不要在需要保留实验数据时删除这些目录。
