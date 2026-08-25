## Hadoop 伪分布式安装

### 修改 core-site.xml 与 hdfs-site.xml

> 你可以直接 vim 文件路径 编辑，也可以 [vscode编辑](../other/vscodessh.md)

```bash
vim $HADOOP_HOME/etc/hadoop/core-site.xml
vim $HADOOP_HOME/etc/hadoop/hdfs-site.xml
```

**core-site.xml**

```xml
<configuration>
  <property>
    <name>hadoop.tmp.dir</name>
    <value>file:/opt/hadoop/tmp</value>
    <description>A base for other temporary directories.</description>
  </property>
  <property>
    <name>fs.defaultFS</name>
    <value>hdfs://localhost:9000</value>
  </property>
</configuration>
```

**hdfs-site.xml**

```xml
<configuration>
  <property>
    <name>dfs.replication</name>
    <value>1</value>
  </property>
  <property>
    <name>dfs.namenode.name.dir</name>
    <value>file:/opt/hadoop/tmp/dfs/name</value>
  </property>
  <property>
    <name>dfs.datanode.data.dir</name>
    <value>file:/opt/hadoop/tmp/dfs/data</value>
  </property>
</configuration>
```

---

### 格式化 NameNode

```bash
hdfs namenode -format
```

① 该命令用于初始化 HDFS 的元数据存储目录（即 `dfs/name`）。
② **只需第一次运行时执行一次**，否则会导致原有数据被清空。

---

### 启动 HDFS

```bash
start-dfs.sh
```

> 若报错找不到 `JAVA_HOME`，需在 `$HADOOP_HOME/etc/hadoop/hadoop-env.sh` 中找到 JAVA_HOME, 取消注释然后等号后面添加jdk的路径
> `export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64`

使用 `jps` 可查看 Hadoop 启动的 Java 进程，如：

![](https://img.makis-life.cn/images/20251110181522747.png?x-oss-process=style/yasuo)

---

### 安全组开放 9870 端口

若在云服务器上运行，需要在控制台安全组中开放 **9870** 端口（用于访问 Hadoop Dashboard）。

以阿里云为例：
![](https://img.makis-life.cn/images/20251110181522748.png?x-oss-process=style/yasuo)

---

### 访问 Hadoop Dashboard

在浏览器访问：

> 如果是桌面版，直接打开firefox输入下面的链接就可以。如果是 server 版，使用 `ip addr show` 查看虚拟机的ip地址，然后在主机的浏览器输入http://<虚拟机ip>:9870

```bash
http://<服务器IP>:9870
```

![](https://img.makis-life.cn/images/20251110181522749.png?x-oss-process=style/yasuo)

---

### 测试上传与计算

```bash
# 创建 Hadoop 用户目录
cd $HADOOP_HOME
hdfs dfs -mkdir -p /user/hadoop

# 新建 input 目录
hdfs dfs -mkdir -p /user/hadoop/input

# 上传配置文件到 HDFS
hdfs dfs -put -f ./etc/hadoop/*.xml /user/hadoop/input

# 删除上次运行产生的输出目录（首次运行时不会报错）
hdfs dfs -rm -r -f /user/hadoop/output

# 运行示例程序 Grep
# 这里的版本号可能已经对不上了，善用 tab 补全命令，也能降低自己打错字的概率
hadoop jar /opt/hadoop/share/hadoop/mapreduce/hadoop-mapreduce-examples-3.5.0.jar grep /user/hadoop/input /user/hadoop/output 'dfs[a-z.]+'

# 查看结果
hdfs dfs -cat /user/hadoop/output/*
```

![](https://img.makis-life.cn/images/20251110181522750.png?x-oss-process=style/yasuo)

---

### 停止 HDFS

```bash
stop-dfs.sh
```

![](https://img.makis-life.cn/images/20251110181522751.png?x-oss-process=style/yasuo)
