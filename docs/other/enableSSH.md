# Ubuntu 26.04 开启 SSH

Ubuntu 默认可能未安装 SSH 服务端。打开终端，按照以下步骤操作。

## 1. 安装 OpenSSH Server

```bash
sudo apt update
sudo apt install -y openssh-server
```

## 2. 启动 SSH 服务并设置开机自启

```bash
sudo systemctl enable --now ssh
```

查看服务状态：

```bash
systemctl status ssh
```

若看到 `active (running)`，说明 SSH 服务已经正常运行。按 `q` 退出状态页面。

## 3. 放行防火墙端口

一般都没开启
如果启用了 UFW 防火墙，放行 OpenSSH：

```bash
sudo ufw allow OpenSSH
sudo ufw status
```

如果 UFW 尚未启用，可根据需要执行：

```bash
sudo ufw enable
```

::: warning 注意
通过远程连接操作服务器时，请先确认 SSH 规则已经放行，再启用防火墙，以免连接中断。
:::

## 4. 查看 Ubuntu 的 IP 地址

```bash
hostname -I
```

也可以使用以下命令查看网卡地址：

```bash
ip a
```

## 5. 从其他设备连接

在另一台 Linux、macOS 或 Windows 设备的终端中执行：

```bash
ssh 用户名@Ubuntu的IP地址
```

例如：

```bash
ssh maki@192.168.1.100
```

首次连接时，输入 `yes` 确认主机指纹，然后输入 Ubuntu 用户密码。

## 常见问题

### 提示 `Connection refused`

检查 SSH 服务是否正在运行，以及是否监听 22 端口：

```bash
systemctl status ssh
sudo ss -tlnp | grep ':22'
```

### 提示 `Permission denied`

一般就是密码不对了，可以使用passwd重置密码
```bash
sudo passwd 用户名
```

使用 whoami 知道当前用户是谁

### 无法从公网连接

除 Ubuntu 本机设置外，还需要检查路由器端口转发、云服务器安全组或上级网络防火墙。不要直接将密码登录的 SSH 服务暴露到公网，建议配置密钥登录并关闭密码认证。
