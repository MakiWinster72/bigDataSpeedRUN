# 大数据技术原理实验指导教程

本项目提供大数据技术原理课程的五个实验及完全分布式集群搭建教程，涵盖 Hadoop、HBase、Hive、Spark 等大数据生态组件，并使用 VitePress 构建中文文档站点。

## 使用版本

| 软件名称      | 版本      |
| ------------- | --------- |
| Ubuntu 虚拟机 | 26.04 LTS |
| Hadoop        | 3.5.0     |
| HBase         | 2.6.6     |
| Hive          | 4.2.0     |
| ZooKeeper     | 3.9.3     |
| Spark         | 4.2.0     |
| OpenJDK       | 17        |

## 快速开始

### 克隆项目

```bash
git clone https://github.com/MakiWinster72/bigDataSpeedRUN.git
cd bigDataSpeedRUN
```

### 安装依赖

```bash
npm install
```

### 启动文档网站

```bash
npm run docs:dev
```

访问 `http://localhost:5173` 查看完整文档。

## 实验流程概览

### 1. 环境准备

主机类型选择：虚拟机、云服务器、WSL（Windows Subsystem for Linux）

> 各有好处，但最建议使用虚拟机
> 使用虚拟机进行实验完全免费，并且可以随时对虚拟机进行快照，随时恢复。即使没看懂乱搞搞崩了，也随时可以重新新建一个。
> 云服务器有免费试用和教育试用，但是设备配置太低(免费服务器多为2核2G服务器)，并且有流量问题（公网流量），还需要自己会配置安全组等。
> 云服务器一般同学只能拿到一台，虚拟机基本上能多开2/3台都可以。

**文件传输**：掌握主机和虚拟机间多种文件传输方式

> 为方便较为进阶的同学的实验，添加了 Docker 的配置，会 docker 的同学直接一键配置就可以！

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

完全分布式集群（Hadoop / HBase / Hive / Spark 等）的搭建记录。
提供物理多机部署记录，以及包含 Hadoop、ZooKeeper、HBase、Hive 和 Spark 的完整 Docker Compose 集群。

### 7. 其他资料

- **向Linux主机传输文件**：主机与虚拟机间的多种文件传输方式
- **资源下载**：软件与安装包下载指引
- **试用 ECS / 试用 RDS**：云资源试用指引

## 贡献名单

23250102226
23251104102
23251104104

## 贡献指南

欢迎为项目做出贡献！请按照以下步骤：

1. Fork 本仓库
2. 创建您的特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交您的更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启一个 Pull Request

## 许可证

本项目采用 MIT 许可证
