# 使用 Docker 完成实验四

本节使用 Docker 直接运行 MySQL、Redis、MongoDB 容器，完成实验四的数据库实验，无需申请 RDS 或安装本地数据库。

- **MySQL 8.4**：替代 [RDS for MySQL](./RDS.md) 实验中的 RDS，完成建库、建表、增删改查；
- **Redis 7.4 + MongoDB 8.0**：配合 [SQL 对比](./SQLcompare.md) 实验（HBase 复用 [实验三的 Docker 环境](../lab3/lab3-docker.md)）。

## 前置条件

开始前请确认：

- 已安装并启动 Docker；
- 已安装 Docker Compose；
- 已安装 VS Code（可选，做 Java 实验时需要）；
- 宿主机已安装 MySQL 客户端（可选，也可以直接 `docker exec` 进容器操作）。

可以在项目根目录检查环境：

```bash
docker --version
docker compose version
```

## 一、启动数据库容器

三个数据库的 Compose 文件位于 `docker/lab4/compose.yaml`。

进入目录并启动服务：

```bash
cd docker/lab4
docker compose up -d
```

> [!tip]
> 后续命令默认在 `docker/lab4/` 目录执行。也可以始终在项目根目录使用 `docker compose -f docker/lab4/compose.yaml ...`。

查看容器状态：

```bash
docker compose ps
```

正常情况下应能看到以下容器处于运行状态：

- `lab4-mysql`
- `lab4-redis`
- `lab4-mongodb`

首次启动 MySQL 需要初始化数据目录，看到 `ready for connections` 日志后即可使用：

```bash
docker compose logs -f mysql
```

看到以下信息后按 `Ctrl+C` 退出：

```text
[Server] /usr/sbin/mysqld: ready for connections.
```

> [!note]
> 容器启动时 MySQL 会自动创建数据库 `mydb`，以及用户 `user`（密码 `password`，允许任意 IP 连接）。root 密码为 `root`。这些值可以在 `compose.yaml` 中修改。

## 二、MySQL 数据库操作（替代 RDS 实验）

### 1. 连接 MySQL

方式一：宿主机安装客户端连接（需要先安装 mysql-client）：

```bash
sudo apt install mysql-client -y
mysql -h 127.0.0.1 -P 3306 -u root -p
```

输入密码 `root` 即可进入。

方式二：直接进入容器：

```bash
docker exec -it lab4-mysql mysql -u root -p
```

两种方式进入后都是 MySQL Shell，后续 SQL 语句完全相同。

### 2. 建库建表

```sql
SHOW DATABASES;

# 使用自动创建的 mydb，或新建一个
CREATE DATABASE IF NOT EXISTS mydb;
USE mydb;

CREATE TABLE user (
 id INT PRIMARY KEY,
 name VARCHAR(50),
 age INT,
 sex ENUM('M','F')
);
```

### 3. 增删改查

插入数据：

```sql
INSERT INTO user (id, name, age, sex)
VALUES (1, 'Alice', 23, 'F');

INSERT INTO user (id, name, age, sex)
VALUES (2, 'Box', 25, 'M');
```

查询数据：

```sql
SELECT * FROM user;
```

更新数据：

```sql
UPDATE user SET age=26
WHERE id=2;

SELECT * FROM user;
```

删除数据：

```sql
DELETE FROM user
WHERE id=1;

SELECT * FROM user;
```

以上操作与 RDS 实验完全一致，只是把远程 RDS 换成了本地容器。

## 三、使用 VS Code 连接 MySQL 容器（可选）

1. 打开 VS Code。
2. 按 `Ctrl+Shift+P` 打开命令面板。
3. 执行 `Dev Containers: Attach to Running Container...`。
4. 选择 `/lab4-mysql`。

容器内自带 MySQL 客户端，连接后可直接在集成终端操作数据库：

```bash
mysql -u root -p
```

> [!tip]
> MySQL 官方镜像默认没有安装 `vim`、`curl` 等工具，需要时可在容器内 `apt update && apt install -y <包名>` 自行安装。

## 四、SQL 对比实验（Redis / MongoDB）

SQL 对比实验需要四种数据库，HBase 复用实验三的 Docker 环境，其余三个由本 Compose 提供。

### 1. Redis

```bash
docker exec -it lab4-redis redis-cli
```

在 Redis Shell 中完成实验：

```bash
HSET student:zhangsan English 69 Math 86 Computer 77
HSET student:lisi English 55 Math 100 Computer 88

HGETALL student:zhangsan
HGET student:zhangsan Computer
HSET student:lisi Math 95
```

### 2. MongoDB

```bash
docker exec -it lab4-mongodb mongosh
```

在 Mongo Shell 中完成实验：

```js
use school
db.student.insertMany([
  { name: "zhangsan", score: { English: 69, Math: 86, Computer: 77 } },
  { name: "lisi", score: { English: 55, Math: 100, Computer: 88 } }
])

db.student.find().pretty()
db.student.find({name:"zhangsan"}, {_id:0, score:1})
db.student.updateOne({name:"lisi"}, {$set: {"score.Math":95}})
```

### 3. Java 客户端（宿主机运行）

数据库在容器中、Java 程序在宿主机运行，JDBC 连接地址指向 `127.0.0.1`。以 MySQL 为例：

```bash
# 宿主机安装 JDK 和 MySQL JDBC 驱动
sudo apt install openjdk-21-jdk libmysql-java -y
```

编写 `MysqlStudent.java`，将连接地址改为 `127.0.0.1`：

```java
import java.sql.*;

public class MysqlStudent {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/school?useSSL=false&serverTimezone=UTC",
            "root", "root");
        Statement stmt = conn.createStatement();
        stmt.executeUpdate("INSERT INTO student VALUES ('scofield', 45, 89, 100)");
        ResultSet rs = stmt.executeQuery("SELECT English FROM student WHERE name='scofield'");
        while (rs.next()) {
            System.out.println("scofield English: " + rs.getInt("English"));
        }
        rs.close();
        stmt.close();
        conn.close();
    }
}
```

编译运行：

```bash
javac -cp /usr/share/java/mysql-connector-java.jar MysqlStudent.java
java -cp .:/usr/share/java/mysql-connector-java.jar MysqlStudent
```

Redis（Jedis）与 MongoDB（driver-sync）程序同理，把连接地址分别改为 `redis://127.0.0.1:6379` 与 `mongodb://127.0.0.1:27017` 即可。

## 五、实验结束与清理

退出容器 Shell 不会停止数据库。需要停止时，在 `docker/lab4/` 目录执行：

```bash
docker compose stop
```

需要再次实验时执行：

```bash
docker compose start
```

彻底删除容器（保留数据卷）：

```bash
docker compose down
```

连数据一起删除：

```bash
docker compose down -v
```

> [!warning]
> `docker compose down -v` 会删除 `docker/lab4/data/` 下的数据库文件，实验数据将全部丢失。

数据库端口一览：

- MySQL：`localhost:3306`
- Redis：`localhost:6379`
- MongoDB：`localhost:27017`
