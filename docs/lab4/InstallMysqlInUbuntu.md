## 安装 MySQL

1. 连接 ECS 服务器

```bash
ssh 用户名@ECS公网IP
```

2. 安装 MySQL（此处以 Ubuntu26.04 为例）

```bash
sudo apt update
sudo apt install mysql-server -y
sudo systemctl start mysql
sudo systemctl enable mysql // 开机自启
```

> 若提示找不到 `mysql-server` 包，先启用 universe 软件仓库：`sudo add-apt-repository universe` 并重新 `sudo apt update`。Ubuntu 26.04 的 `mysql-server` 为 MySQL 8.4。

3. 检查运行状态

```bash
sudo systemctl status mysql
```

![](/images/mysqlInstall/20251203065924507.png)

> mysql 正常运行中

## 配置 mysql

1. 执行安装引导

```bash
sudo mysql_secure_installation
```

按照提示输入 root 密码后，进入选项
第一个选项根据提示选 n 即可
![image.png](/images/mysqlInstall/20251203070843582.png)

删除匿名用户
![image.png](/images/mysqlInstall/20251203070917888.png)

禁止 root 远程连接
![image.png](/images/mysqlInstall/20251203070933782.png)

删除 test database
![image.png](/images/mysqlInstall/20251203071012946.png)

刷新 privileges
![](/images/mysqlInstall/20251205082636201.png)

2. 进入 mysql

```bash
sudo mysql
```

![](/images/mysqlInstall/20251205082636202.png)

> Ubuntu 上 MySQL root 默认使用 `auth_socket` 认证，`sudo mysql` 即可免密进入；如需密码登录可执行 `ALTER USER 'root'@'localhost' IDENTIFIED WITH caching_sha2_password BY '新密码';`

3. **创建用户并允许远程访问：**
  假设密码是 `your_password`，远程 IP 可以用 `%` 表示任意 IP：

```mysql
CREATE USER 'user'@'%' IDENTIFIED BY 'your_password';
```

> %指任意 ip 地址，或填写本机所在 ip 地址
> ![](/images/mysqlInstall/20251205082636203.png)

4. 授予权限（这里是授予所有的 databases 的所有table权限）：

```mysql
GRANT ALL PRIVILEGES ON *.* TO 'user'@'%' WITH GRANT OPTION;
```

![](/images/mysqlInstall/20251205082636204.png)

> 若只赋予某个 database，将" \*.\* "改为 " DATABASE.TABLE " ，对应你要赋予的数据库和表即可。

5. 刷新 PRIVILEGES
   ![](/images/mysqlInstall/20251205082636205.png)
6. 退出 mysql

```mysql
exit
```

## 修改配置文件允许远程访问

编辑配置文件 `/etc/mysql/mysql.conf.d/mysqld.cnf`

```cnf
[mysqld]
bind-address = 0.0.0.0
```

![](/images/mysqlInstall/20251205082636206.png)

> 或使用`sudo mysqld --verbose --help | grep -A 1 "Default options"`查看正在使用哪个配置文件

重启 mysql

```bash
sudo systemctl restart mysql
```

回到本机，远程连接我们的数据库

```bash
mysql -u user -p -h ip地址 --ssl-mode=DISABLED
```

> user 是创建的 mysql 用户名，ip 地址为 ECS 的公网地址，--ssl-mode=DISABLED 指取消加密传输，若有 ssl 证书也可自行配置
