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

## 借助 AI 辅助实验

按下 `Windows` 键，搜索 `Powershell`，会出现一个终端

```
cd ~/Documents
git clone https://gh-proxy.com/https://github.com/MakiWinster72/bigDataSpeedRUN
```

然后你就得到本实验项目的文档和后续用到的代码文件和Docker文件了。

让 AI 打开此目录，进行咨询即可。

## 实验流程概览

### 1. 环境准备

主机类型选择：[虚拟机配置](./lab1/virtualMachine)、[云服务器领取](./other/freeECS)、WSL（Windows Subsystem for Linux）。完成环境选择后，继续进行 [Hadoop 安装](./lab1/hadoopInstall)。

> 各有好处，但最建议使用虚拟机
> 使用虚拟机进行实验完全免费，并且可以随时对虚拟机进行快照，随时恢复。即使没看懂乱搞搞崩了，也随时可以重新新建一个。
> 云服务器有免费试用和教育试用，但是设备配置太低(免费服务器多为2核2G服务器)，并且有流量问题（公网流量），还需要自己会配置安全组等。
> 云服务器一般同学只能拿到一台，虚拟机基本上能多开2/3台都可以。

**[文件传输](./other/otherWaysTransferFileToVM)**：掌握主机和虚拟机间多种文件传输方式
[vscode远程连接](./other/vscodessh.md)：使用 vscode ssh 到 Linux 主机，这样你就可以使用 AI 功能了！也方便自己编辑文件，不再需要学习 vim 等编辑器，当然 vim 还是非常有用的！绝对值得一学。

为方便较为进阶的同学的实验，添加了 Docker 的配置，会 docker 的同学直接一键配置就可以！

### 2. HDFS 实验

**[伪分布式模式](./lab1/PseudoDistributed)**：单节点 Hadoop 环境搭建  
**[完全分布式](./ClusterNote)**：多节点 Hadoop 集群配置  
**[HDFS 操作](./lab2/java)**：文件系统基本命令和使用

### 3. HBase 实验

**[HBase 安装](./lab3/hbaseInstall)**：在 Hadoop 基础上安装 HBase  
**[Java API 操作](./lab3/java)**：HBase 基本命令和表操作

### 4. 数据库实验

**[云数据库领取](./other/freeRDS)**：申请 RDS for MySQL 实例  
**[RDS for MySQL](./lab4/RDS)**：云数据库的使用  
**[SQL 对比](./lab4/SQLcompare)**：传统 SQL 与 NoSQL 的使用对比

### 5. MapReduce

**[编程模型与案例实践](./lab5/java)**：Map 和 Reduce 函数编写、词频统计与数据分析等

### 6. [期末集群搭建](./ClusterNote)
