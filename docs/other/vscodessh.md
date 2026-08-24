# 如何使用 vscode 远程连接到Linux主机

> 使用于 1. 阿里云服务器（有公网地址） 2. 虚拟机 brige（桥接）模式，核心就是要有一个自己电脑和Linux主机通信的ip地址

## 安装 ssh 插件

打开 vscode 插件市场，安装下面插件

Remote - SSH

TODO: 插件截图

当然，你可以把前面三个都安装了

## 连接到 Linux 主机

按下 `Ctrl+Shift+P`, 进入 vscode 的命令模式，搜索ssh

选择 `Remote-SSH 添加新的 ssh 主机`, 回车，输入：

```bash
ssh 用户名@IP地址
# 比如hadoop用户，公网地址是 120.20.41.130, 那么 ssh hadoop@120.20.41.130
```

输入密码，如果成功连接，就可以在文件管理树里面打开 Linux 上的文件了。
TODO: vscode 截图“打开远程主机文件夹”

## 主机密钥认证

> 这一步其实和 hadoop 中免密登录同理，创建自己的密钥，然后传输到远程主机的可信任主机里面，这样远程主机就“信任”这台电脑了，这样就不会每次都要你输入密码

打开 powershell ：

```pwsh
# 生成密钥
ssh-keygen -t ed25519
# 把公钥放在远程主机
type $env:USERPROFILE\.ssh\id_ed25519.pub | ssh hadoop@120.20.41.130 "mkdir -p ~/.ssh && cat >> ~/.ssh/authorized_keys && chmod 700 ~/.ssh && chmod 600 ~/.ssh/authorized_keys"

# 输入 hadoop 用户密码
```

之后 `ssh hadoop@120.20.41.130` 就不会要求你输入密码了，这样vscode里面也不会要求你输入密码了。

## 使用 AI 帮助自己

具体就不说明了，可以在 vscode 插件市场里面安装 pi / codex / claudecode 等，或者使用自己电脑的agent，告诉 AI 可以ssh hadoop@120.20.41.130,然后让他辅助你接下来的实验操作。

当然，你也可以回到 ECS 控制面板，选择“远程登录”，然后使用 阿里云自带的 agent, 就是不太好用就是了，方便在没用过 agent 的同学不需要自己配置。
