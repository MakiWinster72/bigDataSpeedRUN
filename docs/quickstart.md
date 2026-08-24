# 开始

## 资源准备

本教程使用以下组件/软件版本：

| 软件名称      | 版本      |
| ------------- | --------- |
| Ubuntu 虚拟机 | 26.04 LTS |
| Hadoop        | 3.5.0     |
| HBase         | 3.0.0     |
| Hive          | 4.2.0     |
| Zookeeper     | 3.9.5     |
| Spark         | 4.2.0     |
| OpenJDK       | 17        |

> Ubuntu 每两年提供一个lts（long term support）版本, 26.04 意思就是2026年4月版本.

## 实验流程概览

### 1. 环境准备

**虚拟机配置**：安装 Ubuntu 系统，配置网络
**基础软件**：安装 Java、SSH 等必要工具
**文件传输**：掌握主机和虚拟机间多种文件传输方式

### 2. HDFS 实验

**伪分布式模式**：单节点 Hadoop 环境搭建
**完全分布式**：多节点 Hadoop 集群配置
**HDFS 操作**：文件系统基本命令和使用

### 3. HBase 实验

**HBase 安装**：在 Hadoop 基础上安装 HBase
**Shell 操作**：HBase 基本命令和表操作

### 4. 数据库实验

**云数据库**：RDS for MySQL 的使用
**SQL 对比**：传统 SQL 与 NoSQL 的使用对比

### 5. MapReduce

**编程模型**：Map 和 Reduce 函数编写
**案例实践**：词频统计、数据分析等

### 6. 期末集群搭建

## 索引

[实验1：虚拟机安装](./lab1/virtualMachine)
[实验2：Hadoop 集群安装与HDFS的常见命令](./lab1/hadoopInstall)
[实验3：HBase 安装与常见命令](./lab3/hbaseInstall)
[实验4.1：云数据库](./lab4/RDS)
[实验4.2：数据库比较](./lab4/RDS)
[实验5：MapReduce](./lab5/java)
[集群搭建](./ClusterNote)
