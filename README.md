# 大数据技术原理 · 实验指导教程

本项目提供了大数据技术原理课程所涉及的五个实验以及完全分布式搭建的教程，包含 Hadoop、HBase、Hive、Spark 等大数据生态系统的安装与配置指导，并以 VitePress 构建成中文文档站点。

## 🛠️ 使用版本

| 软件名称      | 版本        |
| ------------- | ----------- |
| Ubuntu 虚拟机 | 24.04.4 LTS |
| Hadoop        | 3.4.2       |
| HBase         | 2.6.3       |
| Hive          | 4.2.0       |
| Zookeeper     | 3.8.5       |
| Spark         | 4.0.1       |
| Scala         | 2.13.16     |
| OpenJDK       | 21          |

## 🚀 快速开始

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

## ✨ 站点功能

- **图片点击聚焦查看**：正文图片支持点击放大，可点击遮罩 / 按 `Esc` / 滚动页面退出
- **实验前基础知识**：在实验一之前提供预备知识导读
- **文件传输指南**：「向Linux主机传输文件」置顶于其他资料，涵盖多种传输方式
- **云资源试用指引**：提供试用 ECS、RDS 的指引

## 📚 实验内容

### 1. 实验一：虚拟机环境

- **虚拟机配置**：安装 Ubuntu 系统，配置网络和共享文件夹
- **Hadoop 安装**：Java、SSH 等必要工具安装
- **伪分布式模式**：单节点 Hadoop 环境搭建

### 2. 实验二：HDFS

- **Docker + VS Code 实验**：容器化快速上手
- **HDFS Java**：文件系统基本操作与 API 使用

### 3. 实验三：HBase

- **Docker + VS Code 实验**：容器化快速上手
- **HBase 环境**：在 Hadoop 基础上安装 HBase
- **HBase Java**：表操作与 API 使用

### 4. 实验四：数据库与 NoSQL

- **RDS for MySQL**：云数据库的使用
- **SQL 对比**：传统 SQL 与 NoSQL 的使用对比
- **Ubuntu 安装 MySQL**：本地安装教程

### 5. 实验五：MapReduce

- **MapReduce Python**：Python 实现
- **MapReduce Java**：Java 实现

### 6. 集群搭建实验报告

完全分布式集群（Hadoop / HBase / Hive / Spark 等）的搭建记录。

### 7. 其他资料

- **向Linux主机传输文件**：主机与虚拟机间的多种文件传输方式
- **资源下载**：软件与安装包下载指引
- **试用 ECS / 试用 RDS**：云资源试用指引

## 👥 贡献名单

23250102226
23251104102
23251104104

## 🤝 贡献指南

欢迎为项目做出贡献！请按照以下步骤：

1. Fork 本仓库
2. 创建您的特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交您的更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启一个 Pull Request

## 📄 许可证

本项目采用 MIT 许可证

