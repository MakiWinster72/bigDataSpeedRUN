# 使用 VS Code 连接 Hadoop 容器完成实验二

本节使用项目提供的 Docker Compose Hadoop 集群，并通过 VS Code 直接连接 NameNode 容器，在容器中编写、编译和运行 HDFS Java 程序。

## 前置条件

开始前请确认：

- 已安装并启动 Docker；
- 已安装 Docker Compose；
- 已安装 VS Code；
- VS Code 已安装 **Dev Containers** 扩展；
- 已获取本项目代码，或者自己写！你可以的。

可以在项目根目录检查环境：

```bash
docker --version
docker compose version
```

## 一、启动 Hadoop 集群

Hadoop 集群的 Compose 文件位于 `docker/hadoop/compose.yaml`。

进入 Hadoop 集群目录并启动服务：

```bash
cd docker/hadoop
docker compose up -d
```

> [!tip]
> 后续命令默认在 `docker/hadoop/` 目录执行。也可以始终在项目根目录使用 `docker compose -f docker/hadoop/compose.yaml ...`。

查看容器状态：

```bash
docker compose ps
```

正常情况下应能看到以下容器处于运行状态：

- `hadoop-namenode`
- `hadoop-datanode`
- `hadoop-resourcemanager`
- `hadoop-nodemanager`

![Hadoop 容器运行状态](https://img.makis-life.cn/imagesNEW/20260826165439695.png?x-oss-process=style/yasuo)

检查 HDFS 是否识别到 DataNode：

```bash
docker exec hadoop-namenode hdfs dfsadmin -report
```

输出中出现 `Live datanodes (1)` 表示 HDFS 集群可以正常使用。

![HDFS DataNode 状态](https://img.makis-life.cn/imagesNEW/20260826165610837.png?x-oss-process=style/yasuo)

## 二、使用 VS Code 连接容器

1. 打开 VS Code。
2. 按 `Ctrl+Shift+P` 打开命令面板。
3. 执行 `Dev Containers: Attach to Running Container...`。
4. 选择 `/hadoop-namenode`。
5. 连接成功后，选择“打开文件夹”，输入：

```text
/home/hadoop/lab2-java
```

![](https://img.makis-life.cn/imagesNEW/20260826171055033.png?x-oss-process=style/yasuo)

打开 VS Code 集成终端，检查 Java 和 Hadoop 环境：

```bash
whoami
java -version
javac -version
hadoop version
hdfs getconf -confKey fs.defaultFS
```

`fs.defaultFS` 应输出：

```text
hdfs://namenode:8020
```

容器中即使没有显式设置 `HADOOP_HOME`，只要 `hadoop` 命令可用，就可以完成本实验。

## 三、编译 Java 程序

如果右下角有提示安装插件，那么安装就好：

![](https://img.makis-life.cn/imagesNEW/20260826171652818.png?x-oss-process=style/yasuo)

如果你错过了这个提示，也可以按 Ctrl + Shift + x 进入扩展市场，搜索插件安装。

实验代码位于 `/home/hadoop/lab2-java/`：

```bash
cd /home/hadoop/lab2-java
ls *.java
```

使用 Hadoop 提供的依赖编译全部 Java 文件：

```bash
javac -cp "$(hadoop classpath)" *.java
```

将所有 class 文件打包到一个 JAR 中：

```bash
jar -cvf lab2-hdfs.jar *.class
```

本 JAR 没有指定唯一主类，因此运行时需要在 JAR 文件名后写出要执行的类名：

```bash
hadoop jar lab2-hdfs.jar 类名 参数...
```

如果修改了 Java 文件，请重新执行编译和打包命令。

## 四、准备实验数据

测试数据放在容器的 `/tmp/lab2-data/` 中，避免在项目源码目录中产生临时文件：

```bash
mkdir -p /tmp/lab2-data
printf 'Hello Hadoop Java\n' > /tmp/lab2-data/test.txt
printf 'Append content\n' > /tmp/lab2-data/append.txt
```

清理上一次实验残留并创建 HDFS 实验目录：

```bash
hdfs dfs -rm -r -f /lab2-docker
hdfs dfs -mkdir -p /lab2-docker
```

## 五、完成 HDFS Java 实验

### 1. 上传文件

将本地测试文件上传到 HDFS：

```bash
hadoop jar lab2-hdfs.jar UploadFileHDFS \
  /tmp/lab2-data/test.txt \
  /lab2-docker/test.txt \
  false
```

检查上传结果：

```bash
hdfs dfs -ls /lab2-docker
hdfs dfs -cat /lab2-docker/test.txt
```

参数 `false` 表示目标文件已存在时覆盖；改为 `true` 表示追加到文件结尾。

### 2. 下载文件

```bash
rm -f /tmp/lab2-data/download.txt*

hadoop jar lab2-hdfs.jar DownloadFileHDFS \
  /lab2-docker/test.txt \
  /tmp/lab2-data/download.txt
```

查看下载结果：

```bash
cat /tmp/lab2-data/download.txt
```

再次执行下载命令时，程序会自动使用 `download.txt_new`、`download.txt_new2` 等名称。

### 3. 输出 HDFS 文件内容

```bash
hadoop jar lab2-hdfs.jar CatFileHDFS /lab2-docker/test.txt
```

### 4. 查看文件属性

```bash
hadoop jar lab2-hdfs.jar FileInfoHDFS /lab2-docker/test.txt
```

程序会输出文件权限、大小、修改时间和完整 HDFS 路径。

### 5. 递归列出目录

```bash
hadoop jar lab2-hdfs.jar ListDirHDFS /lab2-docker
```

### 6. 创建和删除文件

创建文件时，程序会自动创建缺失的父目录：

```bash
hadoop jar lab2-hdfs.jar CreateDeleteFileHDFS \
  /lab2-docker/dir1/dir2/file.txt \
  true
```

检查结果：

```bash
hdfs dfs -ls -R /lab2-docker
```

删除文件：

```bash
hadoop jar lab2-hdfs.jar CreateDeleteFileHDFS \
  /lab2-docker/dir1/dir2/file.txt \
  false
```

### 7. 创建和删除目录

创建目录：

```bash
hadoop jar lab2-hdfs.jar CreateDeleteDirHDFS \
  /lab2-docker/example/a/b \
  true \
  false
```

递归删除目录：

```bash
hadoop jar lab2-hdfs.jar CreateDeleteDirHDFS \
  /lab2-docker/example \
  false \
  true
```

三个参数依次表示：HDFS 目录、是否创建、删除时是否递归。

### 8. 在文件开头或结尾追加内容

追加到文件结尾：

```bash
hadoop jar lab2-hdfs.jar AppendFileHDFS \
  /lab2-docker/test.txt \
  /tmp/lab2-data/append.txt \
  true
```

追加到文件开头：

```bash
hadoop jar lab2-hdfs.jar AppendFileHDFS \
  /lab2-docker/test.txt \
  /tmp/lab2-data/append.txt \
  false
```

查看结果：

```bash
hdfs dfs -cat /lab2-docker/test.txt
```

> [!note]
> 开头追加会先把原文件完整读入内存，只适合实验用的小文件。

### 9. 移动文件

```bash
hadoop jar lab2-hdfs.jar MoveFileHDFS \
  /lab2-docker/test.txt \
  /lab2-docker/test-moved.txt
```

检查移动结果：

```bash
hdfs dfs -ls /lab2-docker
```

### 10. 删除文件

```bash
hadoop jar lab2-hdfs.jar DeleteFileHDFS \
  /lab2-docker/test-moved.txt
```

确认文件已经删除：

```bash
hdfs dfs -ls -R /lab2-docker
```

## 六、实验结束与清理

删除 HDFS 中的实验数据：

```bash
hdfs dfs -rm -r -f /lab2-docker
```

删除容器中的临时测试数据和编译产物：

```bash
rm -rf /tmp/lab2-data
cd /home/hadoop/lab2-java
rm -f *.class lab2-hdfs.jar
```

退出 VS Code 容器窗口不会停止 Hadoop。需要停止集群时，在宿主机项目的 `docker/hadoop/` 目录执行：

```bash
docker compose stop
```

需要再次实验时执行：

```bash
docker compose start
```

Hadoop 管理页面：

- NameNode：<http://localhost:9870>
- DataNode：<http://localhost:9864>
- ResourceManager：<http://localhost:8088>
- NodeManager：<http://localhost:8042>
