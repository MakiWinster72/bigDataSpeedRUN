## 创建 Hadoop 用户

> 输入命令 `whoami` 可以知道当前用户叫什么，虽然用当前普通用户也可以安装,
> 根据权限隔离和最小权限原则，一般生产环境也会单独配置hadoop用户
> 所以教程也使用hadoop用户

① 创建 `hadoop` 用户并加入 sudo 组

```bash
sudo useradd -m -s /bin/bash -G sudo hadoop
sudo passwd hadoop
# 这里会让你输入两次密码，输入时是看不见的，不过好像26.04能看见*了
```

> 其实不应该有 -G sudo, 这里意思是将 hadoop 添加到 sudo 组
> 这样 hadoop 用户才能执行带 sudo 的命令，sudo 可以理解为临时获取 root 的权限执行命令
> 既然 hadoop 可以越权的话，那分用户的权限管理就没意义了
> 这里仍然建议添加 -G sudo 是因为同学们对多用户和权限管理还比较模糊，太多命令
> 如果后续需要 sudo 的时候无法执行，可能会一脸懵，不如就直接让hadoop可以sudo算了
> 爱学习的同学可以去掉 -G sudo, 需要 sudo 时使用其他用户或root用户再执行，如apt update

> -m 表示创建用户home目录，此处是 /home/hadoop
> -s 表示制定 shell, 这里是指定 bash 的意思, 还有 zsh,fish 等，例如windows是 powershell, 有兴趣的同学可以学习下。

② 切换到 hadoop 用户

```bash
su - hadoop
```

## 配置 localhost 的 ssh 免密码登录

① 安装 SSH 服务

```bash
# 如果上面没有 -G sudo, 那么现在 hadoop 就无法使用 sudo, 你就无法安装软件了，应该切换到其他用户或root安装
sudo apt update && sudo apt install openssh-server
```

② 登录测试

```bash
ssh localhost
```

> localhost 表示连接自己，可以 `cat /etc/hosts` 查看 hosts 的内容，localhost被映射为127.0.0.1 的本地回环地址，这个在后续《计算机网络》会学习到。
> 这里会让你输入密码

③ 生成密钥并配置免密登录

```bash
ssh-keygen -t ed25519
# 一直回车就行，会默认保存在 ~/.ssh/id_ed25519

cat ~/.ssh/id_ed25519.pub >> ~/.ssh/authorized_keys
# 意思是把这个pub文件的内容输出然后出入到authorized_keys文件中，这样就“信任了localhost”主机


# 更改文件权限
chmod 700 ~/.ssh
chmod 600 ~/.ssh/authorized_keys
```

完成后再次执行 `ssh localhost`，之后登录不再需要密码。

## 安装 Java

① 安装 OpenJDK 17

```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

② 设置环境变量

编辑 `~/.profile`

> 知识点1：
> 不会如何编辑？
> 会 vim 的同学可以 `sudo apt install vim` 然后 `vim ~/.profile`，也许你还会感兴趣 neovim，自己探索吧
> 当然，为照顾大部分同学，这里介绍一下 [vscode ssh 到 Linux 主机](../other/vscodessh.md)

> 知识点2:
> 为什么是 ~/.profile ?
> ~表示用户文件夹，在 MacOS/Linux 中表示 /home/用户名, Windows 中是 C:\Users\用户名
> .表示这是隐藏文件，你可以发现 `ls` 命令看不见它，不过你可以试试 `ls -a`，这时候他就出现了
>
> 你在有些教程中可能会看见让你写入 ~/.bashrc 而不是 ~/.profile
> 区别：bashrc 是 Shell 级别的环境变量，而 profile 是用户级的环境变量，bashrc 会在每一个新建的 bash 加载，profile 会在用户登录时加载
> 像这种系统软件级别(hadoop)用的环境变量，应当写到 hadoop 用户的环境变量更合理，大部分情况是差不多，但因为用户可能还会使用 sh/zsh/fish 等其他 shell, 会导致bashrc根本不生效。

```bash
# 一般Java都会在这个路径下
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH=$PATH:$JAVA_HOME/bin                     # 将jdk添加到系统环境变量

```

使配置生效

```bash
# 因为 profile 是用户登录时才会应用一次，所以即使新建终端也不会应用最新更改，所以我们手动应用
source ~/.profile
```

③ 验证

```bash
java -version
# 应当输出对应的版本，按教程应为 OpenJDK 17
```

---

## 安装 Hadoop

① 下载 Hadoop

> 请前往[资源页](../resources.md#大数据组件)获取 tar 包

② 解压到 `/opt/hadoop`

```bash
# 如果一开始没有 -G sudo, 那么这里你就无法创建这个文件夹，其实应该切换到root执行
sudo mkdir -p /opt/hadoop
sudo tar -xzf hadoop-3.5.0.tar.gz -C /opt/hadoop --strip-components=1
sudo chown -R hadoop:hadoop /opt/hadoop
```

> 把 -xzf 改成 -xzvf, 你就可以看到解压的细节

③ 设置环境变量

编辑 `~/.profile`，添加：

```bash
export HADOOP_HOME=/opt/hadoop
export HADOOP_CONF_DIR=$HADOOP_HOME/etc/hadoop
export PATH=$PATH:$HADOOP_HOME/bin:$HADOOP_HOME/sbin
```

使配置生效

```bash
source ~/.profile
```

④ 验证 Hadoop 是否安装成功

```bash
hadoop version
```

## 测试 Hadoop

① 进入工作目录

```bash
cd /opt/hadoop
```

② 创建输入目录

```bash
mkdir -p input
```

③ 将配置文件复制到输入目录

```bash
cp ./etc/hadoop/*xml ./input
```

④ 运行 Grep 示例

如果之前运行过示例，先删除旧的输出目录：

```bash
rm -rf ./output
```

```bash
./bin/hadoop jar /opt/hadoop/share/hadoop/mapreduce/hadoop-mapreduce-examples-3.5.0.jar grep ./input ./output 'dfs[a-z.]+'
```

⑤ 查看结果

```bash
cat ./output/*
```

## 配置 JAVA_HOME

编辑 `/opt/hadoop/etc/hadoop/hadoop-env.sh`

```bash
vim /opt/hadoop/etc/hadoop/hadoop-env.sh
```

找到：
`# export JAVA_HOME=`

> 如果你使用 vim 可以使用 `/` 进入搜索模式，搜索 JAVA_HOME，然后持续按 n 表示下一个，N 表示上一个
> 如果你使用 vscode, 按 Ctrl+f 即可搜索

改成：
`export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64`
