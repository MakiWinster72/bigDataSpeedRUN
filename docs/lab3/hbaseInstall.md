# 安装 HBase

> [!note]
> 本教程在 Ubuntu 26.04 上演示安装 HBase。请先完成 [Hadoop 伪分布式安装](../lab1/PseudoDistributed.md)。

> [!tip]
> 本课程以虚拟机 / 服务器手动安装为主。会 Docker 的同学也可以改用 [Docker 快捷方式](./lab3-docker.md) 快速启动 HBase。

## 一、环境准备

在 `~/.profile` 中增加 ZooKeeper 与 HBase 的环境变量：

```bash
export ZOOKEEPER_HOME=/usr/local/zookeeper
export PATH=$PATH:$ZOOKEEPER_HOME/bin
export HBASE_HOME=/usr/local/hbase
export PATH=$PATH:$HBASE_HOME/bin
```

保存后执行 `source ~/.profile` 使其生效。

## 二、安装 ZooKeeper

1. 下载并解压 ZooKeeper：

   ```bash
   wget https://mirrors.aliyun.com/apache/zookeeper/zookeeper-3.9.3/apache-zookeeper-3.9.3-bin.tar.gz
   sudo tar -xzf apache-zookeeper-3.9.3-bin.tar.gz -C /usr/local
   sudo mv /usr/local/apache-zookeeper-3.9.3-bin /usr/local/zookeeper
   sudo chown -R hadoop:hadoop /usr/local/zookeeper
   ```

2. 创建配置文件：

   ```bash
   cp $ZOOKEEPER_HOME/conf/zoo_sample.cfg $ZOOKEEPER_HOME/conf/zoo.cfg
   ```

   修改 `zoo.cfg`，设置数据目录与客户端端口：

   ```properties
   dataDir=/usr/local/zookeeper/data
   clientPort=2181
   ```

   创建数据目录：

   ```bash
   sudo mkdir -p /usr/local/zookeeper/data
   ```

3. 启动 ZooKeeper：

   ```bash
   zkServer.sh start
   zkServer.sh status
   ```

## 三、安装 HBase

1. 下载并解压 HBase（Hadoop 3 版本）：

   ```bash
   wget https://mirrors.aliyun.com/apache/hbase/2.6.6/hbase-2.6.6-hadoop3-bin.tar.gz
   sudo tar -xzf hbase-2.6.6-hadoop3-bin.tar.gz -C /usr/local
   sudo mv /usr/local/hbase-2.6.6-hadoop3 /usr/local/hbase
   sudo chown -R hadoop:hadoop /usr/local/hbase
   ```

2. 配置 HBase：

   编辑 `$HBASE_HOME/conf/hbase-site.xml`，添加最小配置：

   ```xml
   <?xml version="1.0"?>
   <?xml-stylesheet type="text/xsl" href="configuration.xsl"?>
   <configuration>
     <!-- true 是分布式模式；false 是单机模式（HBase 与 ZooKeeper 运行在同一 JVM） -->
     <property>
       <name>hbase.cluster.distributed</name>
       <value>true</value>
     </property>
     <!-- HBase 根目录，保存在 HDFS 的 /hbase 下 -->
     <property>
       <name>hbase.rootdir</name>
       <value>hdfs://localhost:9000/hbase</value>
     </property>
     <property>
       <name>hbase.zookeeper.quorum</name>
       <value>localhost</value>
     </property>
     <property>
       <name>hbase.zookeeper.property.dataDir</name>
       <value>/usr/local/zookeeper/data</value>
     </property>
     <property>
       <name>hbase.zookeeper.property.clientPort</name>
       <value>2181</value>
     </property>
     <property>
       <name>hbase.unsafe.stream.capability.enforce</name>
       <value>false</value>
     </property>
   </configuration>
   ```

## 四、配置 HBase 环境变量

1. 打开配置文件：

   ```bash
   vim $HBASE_HOME/conf/hbase-env.sh
   ```

2. 查找并设置以下内容：

   ```bash
   export HBASE_MANAGES_ZK=false
   export JAVA_HOME=/usr/lib/jvm/jdk17
   export HBASE_CLASSPATH=/usr/local/hadoop/etc/hadoop
   export HBASE_DISABLE_HADOOP_CLASSPATH_LOOKUP="true"
   ```

   其中 `HBASE_MANAGES_ZK=false` 表示使用我们单独安装的 ZooKeeper，而不是 HBase 自带的。

3. 保存并退出，在 `vim` 中输入 `:wq`。

## 五、启动 HBase

1. 初始化 HBase 在 HDFS 中的目录：

   ```bash
   hdfs dfs -mkdir -p /hbase
   hdfs dfs -chown hadoop:hadoop /hbase
   ```

2. 启动 HBase：

   ```bash
   start-hbase.sh
   ```

3. 检查 HBase 状态：

   ```bash
   hbase shell
   ```

   在 shell 中输入：

   ```ruby
   status
   ```

   若显示活动 Master 和 RegionServer，则启动成功。可用 `jps` 查看进程，应能看到 `HMaster` 和 `HRegionServer`。

## 六、测试 HBase

1. 创建表：

   ```ruby
   create 'test', 'cf'
   ```

2. 插入数据：

   ```ruby
   put 'test', 'row1', 'cf:col1', 'value1'
   ```

3. 查询数据：

   ```ruby
   get 'test', 'row1'
   ```

## 七、停止 HBase

```bash
stop-hbase.sh
```
