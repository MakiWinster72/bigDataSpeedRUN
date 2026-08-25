# 实验前需要了解的基础知识

本项目的大部分操作都在 Ubuntu Linux 中完成。开始安装 Hadoop、HBase 等组件前，建议先理解下面这些概念。你不需要熟练掌握 Linux，但至少要能看懂路径、命令、环境变量和权限相关的操作。

## Linux 的文件系统：所有内容都在 `/` 下

Windows 常用 `C:`、`D:` 等盘符区分磁盘，而 Linux 把所有磁盘、分区和设备统一挂载到一棵目录树中，最顶层叫作**根目录**，写作 `/`。

初学时，可以暂时把 `/` 理解成 Windows 的 `C:\`：

| Windows | Linux | 含义 |
| --- | --- | --- |
| `C:\` | `/` | 文件系统的起点 |
| `C:\Users\maki` | `/home/maki` | 用户的个人目录 |
| `C:\Users\maki\Downloads` | `/home/maki/Downloads` | 用户的下载目录 |
| `C:\Program Files` | `/opt`、`/usr/local` | 常用于存放额外安装的软件 |

> [!NOTE]
> Linux 并不是“没有分区”，而是没有使用盘符展示分区。其他磁盘或分区会被挂载到某个目录，例如 `/mnt/data`。对使用者来说，它们仍位于同一棵目录树中。

### 本项目常见目录

| 目录 | 用途 |
| --- | --- |
| `/home/用户名` | 用户主目录，用来保存个人文件和配置 |
| `~` | 当前用户主目录的简写，例如用户 `hadoop` 的 `~` 通常是 `/home/hadoop` |
| `/opt` | 可选的第三方软件目录；本实验可将手动下载的软件放在这里 |
| `/usr/local` | 本机自行安装的软件也常放在这里 |
| `/usr/lib/jvm` | Ubuntu 通过软件包安装 JDK 时常见的位置 |
| `/etc` | 系统和服务的配置文件 |
| `/var/log` | 系统及部分服务的日志 |
| `/tmp` | 临时文件，内容可能被系统自动清理 |

`/opt` 并不是唯一正确的软件安装位置。为了让实验目录统一，可以约定将 Hadoop、HBase、Spark 等手动下载的软件集中放在 `/opt` 或 `/usr/local`，不要一部分放在下载目录，另一部分放在主目录。

## 路径：绝对路径和相对路径

以 `/` 开头的是**绝对路径**，它从根目录开始描述文件位置：

```bash
/opt/hadoop/etc/hadoop/core-site.xml
```

不以 `/` 开头的是**相对路径**，它相对于当前所在目录：

```bash
cd /opt/hadoop
cd etc/hadoop
```

上面第二条命令中的 `etc/hadoop`，实际指向 `/opt/hadoop/etc/hadoop`。

常见的路径符号：

| 符号 | 含义 |
| --- | --- |
| `/` | 根目录，或路径之间的分隔符 |
| `~` | 当前用户的主目录 |
| `.` | 当前目录 |
| `..` | 上一级目录 |
| `-` | 对 `cd` 命令来说，表示上一次所在的目录 |

可以使用以下命令确认自己在哪里、目录中有什么：

```bash
pwd          # 显示当前目录
ls           # 列出当前目录中的文件
ls -la       # 包括隐藏文件，并显示详细信息
mkdir test   # 创建名为 test 的目录
cd /opt      # 进入 /opt
cd ..        # 返回上一级目录
cd ~         # 返回当前用户的主目录
```

这些短命令大多来自英文单词或短语：

| 命令 | 英文原词 | 含义 |
| --- | --- | --- |
| `cd` | **change directory** | 切换当前所在目录 |
| `mkdir` | **make directory** | 创建新目录，其中 `dir` 是 `directory` 的缩写 |
| `ls` | **list** | 列出目录中的文件和子目录 |

记住英文原词后，命令会更容易理解。例如 `mkdir test && cd test` 就是“创建 `test` 目录，然后进入该目录”。

> Linux 路径区分大小写。`Hadoop`、`hadoop` 和 `HADOOP` 是三个不同的名称。

## Shell：接收并执行命令的程序

**Shell** 是用户与操作系统交互的一层程序。你在终端中输入命令，Shell 负责解析并执行。Ubuntu 常见的 Shell 是 Bash，此外还有 Zsh 等。

可以查看当前登录 Shell：

```bash
echo $SHELL
```

一行命令通常由“命令 + 选项 + 参数”组成：

```bash
ls -l /opt
```

其中：

- `ls` 是命令；
- `-l` 是选项，要求显示详细信息；
- `/opt` 是参数，表示要查看的目录。

### 常用 Shell 符号

| 符号 | 示例 | 作用 |
| --- | --- | --- |
| `#` | `# 这是一条注释` | 注释，Shell 不执行其后的内容 |
| `&&` | `mkdir test && cd test` | 前一条命令成功后再执行下一条 |
| `\|` | `ps aux \| grep java` | 将前一条命令的输出交给下一条命令 |
| `>` | `echo hello > file.txt` | 覆盖写入文件 |
| `>>` | `echo hello >> file.txt` | 追加写入文件 |
| `*` | `ls *.xml` | 匹配任意多个字符 |
| `$()` | `echo $(pwd)` | 先执行括号中的命令，再使用其输出 |

Shell 脚本就是将多条命令写入一个文件，通常以 `.sh` 结尾：

```bash
chmod +x install.sh
./install.sh
```

也可以明确交给 Bash 执行：

```bash
bash install.sh
```

## 环境变量：给程序使用的全局参数

环境变量可以理解为 Shell 和程序都能读取的“带名字的配置值”。变量名通常使用大写字母。

例如：

```bash
export JAVA_HOME=/usr/lib/jvm/jdk21
export HADOOP_HOME=/opt/hadoop
export PATH=$JAVA_HOME/bin:$HADOOP_HOME/bin:$PATH
```

它们分别表示：

- `JAVA_HOME`：JDK 的安装目录；
- `HADOOP_HOME`：Hadoop 的安装目录；
- `PATH`：Shell 查找可执行命令的目录列表。

变量名前加 `$` 表示读取变量的值：

```bash
echo $JAVA_HOME
```

假设 `JAVA_HOME=/usr/lib/jvm/jdk21`，那么：

```bash
$JAVA_HOME/bin/java
```

会被 Shell 解析成：

```bash
/usr/lib/jvm/jdk21/bin/java
```

### 为什么配置 `PATH`

如果 Java 的 `bin` 目录不在 `PATH` 中，必须输入完整路径：

```bash
/usr/lib/jvm/jdk21/bin/java -version
```

加入 `PATH` 后，在任意目录都可以直接执行：

```bash
java -version
```

`PATH` 中的多个目录使用冒号 `:` 分隔。配置时保留原来的 `$PATH`，否则可能导致 `ls`、`cp` 等已有命令无法正常找到。

### 临时配置和永久配置

直接在终端中执行 `export` 只对当前 Shell 会话有效。关闭终端或重新登录后，设置就会消失。

若要长期生效，可以把配置写入 `~/.profile` 或 `~/.bashrc`：

```bash
export JAVA_HOME=/usr/lib/jvm/jdk21
export HADOOP_HOME=/opt/hadoop
export PATH=$JAVA_HOME/bin:$HADOOP_HOME/bin:$PATH
```

修改后，可以重新登录，也可以在当前 Shell 中执行：

```bash
source ~/.profile
```

`source` 的作用是让当前 Shell 立即读取并执行配置文件。

> [!TIP]
> 如果“明明配置了环境变量，命令仍然找不到”，先执行 `source ~/.profile`，再用 `echo $JAVA_HOME`、`echo $HADOOP_HOME` 和 `which java` 检查。

## 用户、权限与 `sudo`

Linux 是多用户系统。普通用户默认不能随意修改系统目录，因此向 `/opt`、`/usr/local` 或 `/etc` 写入文件时，可能需要管理员权限。

```bash
sudo mkdir -p /opt/hadoop
```

`sudo` 表示以管理员身份执行这一条命令。不要为了省事长期使用 root 用户，也不要给所有文件设置 `777` 权限。

使用 `ls -l` 可以查看权限和所有者：

```text
-rwxr-xr-- 1 hadoop hadoop 1024 Jan 1 10:00 start.sh
```

其中 `r`、`w`、`x` 分别表示：

- `r`：读取；
- `w`：写入；
- `x`：执行。

常用权限命令：

```bash
chmod +x start.sh                  # 添加执行权限
sudo chown -R hadoop:hadoop /opt/hadoop  # 修改目录所有者和所属组
```

`-R` 表示递归处理目录中的全部文件，使用前要确认路径正确。

## 软件包、压缩包与安装目录

Ubuntu 使用 `apt` 管理软件包：

```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

Hadoop、HBase 等组件通常以 `.tar.gz` 压缩包提供。下载后需要解压，再移动到统一目录：

```bash
wget 下载地址

tar -xzf hadoop-x.y.z.tar.gz
sudo mv hadoop-x.y.z /opt/hadoop
sudo chown -R "$USER":"$USER" /opt/hadoop
```

这里要区分三个概念：

1. **压缩包**：例如 `hadoop-x.y.z.tar.gz`；
2. **解压后的目录**：例如 `hadoop-x.y.z/`；
3. **最终安装目录**：例如 `/opt/hadoop`，也就是 `HADOOP_HOME` 指向的位置。

## 编辑配置文件

本项目会频繁修改 `.xml`、`.sh`、`.profile` 等文本文件。可以使用 `nano` 或 `vim`：

```bash
nano ~/.profile
sudo vim /opt/hadoop/etc/hadoop/core-site.xml
```

初学者使用 `nano` 时：

- `Ctrl + O`：保存；
- `Enter`：确认文件名；
- `Ctrl + X`：退出。

修改重要配置前，建议先复制备份：

```bash
cp core-site.xml core-site.xml.bak
```

## 进程、服务和端口

Hadoop、HBase、ZooKeeper 等组件启动后，会作为进程持续运行。Java 组件可以使用 `jps` 查看：

```bash
jps
```

也可以使用：

```bash
ps aux | grep java
```

服务通常会监听一个端口，例如 Hadoop NameNode Web UI 常使用 `9870`。检查端口是否监听：

```bash
ss -lntp
```

常见的访问地址：

```text
http://localhost:9870
http://服务器IP:9870
```

其中：

- `localhost` 或 `127.0.0.1` 表示当前机器；
- 从宿主机访问虚拟机时，应使用虚拟机的 IP；
- 从本地访问云服务器时，还需要在云平台安全组和系统防火墙中放行对应端口。

## SSH 与多台机器之间传输文件

完全分布式实验需要在多台虚拟机或服务器之间操作。SSH 用于远程登录：

```bash
ssh 用户名@服务器IP
```

`scp` 用于复制文件：

```bash
scp file.txt 用户名@服务器IP:/home/用户名/
scp -r /opt/hadoop 用户名@服务器IP:/opt/
```

其中 `-r` 表示递归复制整个目录。配置集群时，还会使用 SSH 密钥实现免密登录。

## 命令执行失败时怎么检查

看到报错后，不要连续重复执行同一条命令。按下面的顺序检查：

1. 使用 `pwd` 确认当前目录；
2. 使用 `ls -la` 确认文件是否存在；
3. 检查命令和路径的大小写；
4. 使用 `echo $JAVA_HOME` 等命令检查环境变量；
5. 使用 `whoami` 确认当前用户；
6. 检查是否缺少读取、写入或执行权限；
7. 查看组件输出的报错和日志，不要只看最后一行；
8. 确认软件版本及配置文件中的路径一致。

建议在开始后续实验前，能够独立理解并执行以下命令：

```bash
pwd
ls -la
cd /opt
mkdir test
cp source.txt target.txt
mv old.txt new.txt
rm file.txt
echo $PATH
source ~/.profile
chmod +x script.sh
ps aux | grep java
ssh user@host
```

> [!WARNING]
> `rm` 会直接删除文件，通常没有回收站。尤其是使用 `sudo rm -rf` 前，必须再次确认路径是否正确。
