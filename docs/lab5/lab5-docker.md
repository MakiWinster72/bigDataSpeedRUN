# 使用 Docker 完成实验五

实验五复用项目现有的 Hadoop 集群，不需要创建新的 Compose 集群。MapReduce 作业使用 HDFS 保存输入和输出，并由 YARN 调度执行。

## 前置条件

- 已安装并启动 Docker；
- 已安装 Docker Compose；
- 已安装 VS Code；
- VS Code 已安装 **Dev Containers** 扩展；
- 已获取本项目代码。

## 一、启动 Hadoop 集群

```bash
cd docker/hadoop
docker compose up -d --build
```

检查四个 Hadoop 容器：

```bash
docker compose ps
```

检查 HDFS 和 YARN：

```bash
docker exec hadoop-namenode hdfs dfsadmin -report
docker exec hadoop-resourcemanager yarn node -list
```

正常情况下应看到一个存活的 DataNode 和一个正在运行的 NodeManager。

## 二、使用 VS Code 连接 NameNode

1. 打开 VS Code；
2. 按 `Ctrl+Shift+P`；
3. 执行 `Dev Containers: Attach to Running Container...`；
4. 选择 `/hadoop-namenode`；
5. 打开 `/home/hadoop/lab5/code`。

该目录与宿主机的 `docs/lab5/code/` 实时同步。

检查环境：

```bash
whoami
java -version
javac -version
hadoop version
hdfs getconf -confKey fs.defaultFS
yarn node -list
```

## 三、编译 MapReduce 程序

在 VS Code 容器终端执行：

```bash
cd /home/hadoop/lab5/code
rm -rf build
mkdir build
javac -cp "$(hadoop classpath)" -d build *.java
jar -cvf lab5-mapreduce.jar -C build .
```

JAR 包中包含三个作业的主类：

- `MergeDriver`：合并并去重；
- `SortDriver`：整数排序并生成序号；
- `GPDriver`：挖掘祖孙关系。

## 四、运行实验

完整测试数据及命令参见：[MapReduce Java](./java.md)。

三个作业的运行格式分别是：

```bash
hadoop jar lab5-mapreduce.jar MergeDriver 输入目录 输出目录
hadoop jar lab5-mapreduce.jar SortDriver 输入目录 输出目录
hadoop jar lab5-mapreduce.jar GPDriver 输入目录 输出目录
```

提交作业后可以查看 YARN 页面：<http://localhost:8088>。

查看 HDFS 输出：

```bash
hdfs dfs -cat 输出目录/part-*
```

> [!warning]
> Hadoop 不允许输出目录预先存在。如果重复运行作业，应先执行 `hdfs dfs -rm -r -f 输出目录`。

## 五、清理和停止

删除编译产物：

```bash
cd /home/hadoop/lab5/code
rm -rf build lab5-mapreduce.jar
```

退出 VS Code 容器窗口不会停止 Hadoop。在宿主机的 `docker/hadoop/` 目录停止集群：

```bash
docker compose stop
```

再次启动：

```bash
docker compose start
```

管理页面：

- NameNode：<http://localhost:9870>
- DataNode：<http://localhost:9864>
- ResourceManager：<http://localhost:8088>
- NodeManager：<http://localhost:8042>
