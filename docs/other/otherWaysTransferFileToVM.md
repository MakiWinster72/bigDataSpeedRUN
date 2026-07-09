本文章是除共享文件夹外，主机与虚拟机沟通传输文件的方法。

## FileZilla

下载软件 [FileZilla](https://filezilla-project.org/)

安装好后，在上方:

![](https://img.makis-life.cn/imagesNEW/20260709115545423.png?x-oss-process=style/yasuo)

Host: 虚拟机ip
username: 用户名
Password: 密码
Port: 22

然后点击快速连接，如果连不上，请检查 Ubuntu 是否开启 ssh 了。

> 开启ssh: sudo apt install openssh-server
> 然后 systemctl enable --now ssh

现在就很方便传输文件了。

## scp

### ① 获取虚拟机 IP 地址

1. 在 Ubuntu 虚拟机终端执行：

```bash
ip addr show
```

1. 找到 `eth0` 下的 `inet` 地址，比如：

```
inet 192.168.56.101/24
```

这里 `192.168.56.101` 就是虚拟机 IP。

### ② 使用 SCP 传文件

**SCP（Secure Copy）** 通过 SSH 传输文件，需要虚拟机开启 SSH 服务：

```bash
sudo apt install -y openssh-server
sudo systemctl enable --now ssh
```

#### 从 Windows 传文件到 Ubuntu

1. 使用 **PowerShell/命令提示符**：

```powershell
scp C:\Users\Maki\Documents\file.txt username@ip地址:/home/username/
```

- `C:\Users\Maki\Documents\file.txt`：Windows 文件路径
- `username`：Ubuntu 用户名
- `/home/username/`：虚拟机目标路径

1. 输入虚拟机密码后，文件即可传输。

#### 从 Ubuntu 发文件到 Windows

```bash
scp username@ip地址:/home/username/file.txt C:\Users\Maki\Downloads\
```

## Python HTTP Server

> 此方法适用于 Ubuntu Desktop, 就是依赖虚拟机里面有浏览器

#### Windows 启动 Python http 服务器

按下`Win+R`，输入 cmd，回车
![](https://img.makis-life.cn/images/20251110181534127.png?x-oss-process=style/yasuo)

复制要共享的文件夹的路径，在 cmd 中输入`cd 路径`，回车
![](https://img.makis-life.cn/images/20251110181534128.png?x-oss-process=style/yasuo)

> 注意路径是否有空格，比如有同学的 Windows 用户名有空格，或者最后文件夹是 shared folder 等，路径需要用**双引号**括起来。

转入到目标文件夹后，输入

```bash
python -m http.server -p 8000  #可以手动指定端口
```

出现下图情况就是 Python 未安装，或者环境变量没配置好，请安装 Python 。
![](https://img.makis-life.cn/images/20251110181534129.png?x-oss-process=style/yasuo)

> 访问 [Python](https://www.python.org/downloads/windows/), 下载 msi package就可以，安装的时候记得勾选类似 “add to path” 的选项

#### 获取 windows IP 地址

在 cmd 中输入`ipconfig`即可查看 ipv4 地址。
![](https://img.makis-life.cn/images/20251110181534130.png?x-oss-process=style/yasuo)
记住图中 ipv4 地址，常见 192 或 172 开头。

在虚拟机中，打开浏览器，一般默认安装了 Firefox。
在地址栏里面输入:

```
http://WindowIP地址:8000
```

即可看见主机共享的文件夹了。

#### Server 无图形界面可采用如下方法

> sudo apt install -y wget curl

- 使用 `wget` 下载文件：

  ```bash
  wget http://WindowIP地址:8000/文件名.zip
  ```
