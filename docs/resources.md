## 系统

> 避免网络问题，均使用国内镜像站(阿里云)下载。

[阿里云](https://mirrors.aliyun.com/ubuntu-releases/)
可选择[desktop](<lab1/virtualMachine.md#Ubuntu Desktop>)或[server](<lab1/virtualMachine.md#Ubuntu Server>)进行安装。

里面的数字表示版本号，ubuntu的版本号是 年份.月份，例如 26.04 是 2026年4月的版本。

lts 表示长期支持版，每两年一个 lts 版本，26年往前递推。

### 服务器

[领取 ECS 服务器](other/freeECS.md)

### 云数据库

[领取 RDS 云数据库](other/freeRDS.md)

## 大数据组件

| 组件      | 下载地址                                                 |
| --------- | -------------------------------------------------------- |
| Hadoop    | [跳转](https://mirrors.aliyun.com/apache/hadoop/common/) |
| HBase     | [跳转](https://mirrors.aliyun.com/apache/hbase/)         |
| ZooKeeper | [跳转](https://mirrors.aliyun.com/apache/zookeeper/)     |
| Hive      | [跳转](https://mirrors.aliyun.com/apache/hive/)          |
| Spark     | [跳转](https://mirrors.aliyun.com/apache/spark/)         |

> 上述复制连接后，若为阿里云服务器，可更换为内网链接：
> ECS VPC网络访问地址: <http://mirrors.cloud.aliyuncs.com/>
> ECS 经典网络访问地址: <http://mirrors.aliyuncs.com/>

## JAVA

```bash
# 在 ubuntu 中使用
sudo apt upodate && sudo apt install openjdk-17-jdk
# 如果想安装其他版本，替换17为 11/17/21/25 即可，这些都是 lts 版本
```
