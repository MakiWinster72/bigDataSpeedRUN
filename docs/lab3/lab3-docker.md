# 使用 VS Code 和 Docker 完成实验三

> [!note]
> 本页是给会 Docker 的同学提供的快捷方式。课程主体教学不依赖 Docker，请优先按 [安装 HBase](./hbaseInstall.md) 在虚拟机中手动安装。

本实验使用 Hadoop HDFS、ZooKeeper 和 HBase，并通过 VS Code Dev Containers 进入 HBase 容器编写与运行 Java 程序。

## 前置条件

- 已安装并启动 Docker；
- 已安装 Docker Compose；
- 已安装 VS Code；
- VS Code 已安装 **Dev Containers** 扩展；
- 已获取本项目代码。

## 一、启动 Hadoop

HBase 将数据保存到 Hadoop HDFS，因此必须先启动 Hadoop：

```bash
cd docker/hadoop
docker compose up -d
```

检查 HDFS：

```bash
docker exec hadoop-namenode hdfs dfsadmin -report
```

输出中出现 `Live datanodes (1)` 后再继续。

## 二、启动 HBase

回到项目根目录并启动 HBase：

```bash
cd ../hbase
docker compose up -d --build
```

首次构建会通过阿里云镜像下载 HBase 2.6.6 Hadoop 3 安装包，耗时取决于网络速度。

查看状态和启动日志：

```bash
docker compose ps
docker compose logs -f hbase
```

看到以下信息后按 `Ctrl+C` 退出日志查看：

```text
HBase Master 和 RegionServer 已启动。
```

检查 HBase：

```bash
docker exec -i hbase hbase shell <<'EOF'
status
exit
EOF
```

## 三、使用 VS Code 连接 HBase 容器

1. 打开 VS Code；
2. 按 `Ctrl+Shift+P`；
3. 执行 `Dev Containers: Attach to Running Container...`；
4. 选择 `/hbase`；
5. 打开 `/home/hadoop/lab3/code` 文件夹。

该目录已与宿主机的 `docs/lab3/code/` 实时同步。

如果集成终端默认使用 `sh`，可执行：

```sh
bash
```

也可以执行 `Terminal: Select Default Profile`，选择 `/bin/bash`，然后新建终端。

检查环境：

```bash
java -version
javac -version
hbase version
hbase classpath
```

## 四、准备 HBase 测试表

在 VS Code 容器终端执行：

```bash
hbase shell <<'EOF'
create 'mytable', 'cf1'
put 'mytable', 'row1', 'cf1:name', 'Alice'
put 'mytable', 'row2', 'cf1:name', 'Bob'
scan 'mytable'
exit
EOF
```

## 五、完成 Java 实验

```bash
cd /home/hadoop/lab3/code
javac -cp "$(hbase classpath)" *.java
```

依次执行：

```bash
java -cp ".:$(hbase classpath)" ListTables
java -cp ".:$(hbase classpath)" ScanTable mytable
java -cp ".:$(hbase classpath)" ModifyColumnFamily mytable add newcf
java -cp ".:$(hbase classpath)" ModifyColumnFamily mytable delete newcf
java -cp ".:$(hbase classpath)" CountRows mytable
java -cp ".:$(hbase classpath)" TruncateTable mytable
```

再次统计，结果应为 `0`：

```bash
java -cp ".:$(hbase classpath)" CountRows mytable
```

详细说明参见：[HBase Java](./java.md)。

## 六、实验结束与清理

删除测试表：

```bash
docker exec -i hbase hbase shell <<'EOF'
disable 'mytable'
drop 'mytable'
exit
EOF
```

删除 Java 编译产物：

```bash
rm -f docs/lab3/code/*.class docs/lab3/code/lab3-hbase.jar
```

停止 HBase：

```bash
cd docker/hbase
docker compose stop
```

停止 Hadoop：

```bash
cd ../hadoop
docker compose stop
```

管理页面：

- HBase Master：`http://localhost:16010`
- HBase RegionServer：`http://localhost:16030`
- Hadoop NameNode：`http://localhost:9870`
