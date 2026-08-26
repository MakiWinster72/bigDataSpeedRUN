# 本教程使用Ubuntu 26.04 LTS

这一步需要打开电脑的虚拟化支持，一般现在电脑都默认打开了，可以先试试下面的实验步骤，如果发现无论如何虚拟机都无法启动，请搜索“电脑型号+进入BIOS”以及“电脑型号+启用虚拟化“

因为大家电脑主板不一，操作不一样，这里就不写 `启用虚拟化` 的教程了

> [!warning] BIOS 的配置对电脑影响非常大，请一定要根据网络视频教程操作！

## 下载系统镜像

[前往资源页](../resources.md) 获取系统镜像

然后选择你的软件 => [VMWare](#vmware) [VirtualBox](#virtualbox)

## VMWare

1. 下载好ISO文件后，点击左上角的`文件`，新建一个虚拟机
   ![Pasted image 20251209230644](https://img.makis-life.cn//images/20251210071449582.png?x-oss-process=style/yasuo)
2. 选择典型安装
   ![Pasted image 20251209230721](https://img.makis-life.cn//images/20251210071449583.png?x-oss-process=style/yasuo)
3. 点击`浏览`，选中刚才下载好的ISO文件
   ![Pasted image 20251209230803](https://img.makis-life.cn//images/20251210071449584.png?x-oss-process=style/yasuo)
4. 填写信息
   ![Pasted image 20251209230845](https://img.makis-life.cn//images/20251210071449585.png?x-oss-process=style/yasuo)
5. 一直下一步到这，选择`自定义硬件`
   ![Pasted image 20251209230920](https://img.makis-life.cn//images/20251210071449586.png?x-oss-process=style/yasuo)
6. 网络改为桥接模式

> 这一步为了让虚拟机有独立ip，后续需要通过ip进行通信。注意校园网似乎不支持桥接模式(没有DHCP)，如果发现选择了桥接模式后，虚拟机无法上网，可以让电脑连接手机热点，然后重启虚拟机

<div id="network"></div>

![Pasted image 20251209231010](https://img.makis-life.cn//images/20251210071449587.png?x-oss-process=style/yasuo)

1. 点击关闭，然后完成

> [!info]
>
> 请选择:
> [安装Ubuntu桌面版](<#Ubuntu Desktop>)
> [安装Ubuntu服务器版(无图形界面)](<#Ubuntu Server>)
>
> 其实即使安装桌面版，我们后续也只是用终端，和服务器版没区别。
> 不过桌面版可以鼠标操作，看起来没那么“高深”
> 服务器版占用内存较低，方便多开
> 大家放心，只要做好了 SSH, 直接让 Agent 帮你操作就行。

## VirtualBox

1. 下载好ISO文件后，点击左上角的“新建”
   ![](https://img.makis-life.cn/images/20251110181431330.png?x-oss-process=style/yasuo)
2. 填入虚拟机名字，例如`ubuntu` ，取消勾选`Proceed with Unattended Installation`
   ![](https://img.makis-life.cn/images/20251110181431331.png?x-oss-process=style/yasuo)
3. 展开`Specify virtual hardware`,可以更改虚拟机性能
   ![](https://img.makis-life.cn/images/20251110181431332.png?x-oss-process=style/yasuo)
   建议保留默认设置即可，后续搭建集群要多开，不建议加大内存。
   点击完成。
4. **先别启动虚拟机**，点击设置
   ![](https://img.makis-life.cn/images/20251110181431333.png?x-oss-process=style/yasuo)
5. 在“网络”>“网卡1”>Attached to,更改为桥接网卡，英文为`Brige`模式。

> 这一步为了让虚拟机有独立ip，后续需要通过ip进行通信。注意校园网似乎不支持桥接模式(没有DHCP)，如果发现选择了桥接模式后，虚拟机无法上网，可以让电脑连接手机热点，然后重启虚拟机

![](https://img.makis-life.cn/images/20251110181431334.png?x-oss-process=style/yasuo)

点击确定，启动虚拟机。

如果无法启动，请搜索“电脑型号+进入BIOS”以及“电脑型号+启用虚拟化“

> [!info]
>
> 请选择:
> [安装Ubuntu桌面版](<#Ubuntu Desktop>)
> [安装Ubuntu服务器版(无图形界面)](<#Ubuntu Server>)
>
> 其实即使安装桌面版，我们后续也只是用终端，和服务器版没区别。
> 不过桌面版可以鼠标操作，看起来没那么“高深”
> 服务器版占用内存较低，方便多开
> 大家放心，只要做好了 SSH, 直接让 Agent 帮你操作就行。

## Ubuntu Desktop

<div id="ubuntudesktop"></div>

1. 点击try or install ubuntu
   ![](https://img.makis-life.cn/images/20251110181431335.png?x-oss-process=style/yasuo)

2. 建议选英文
   ![](https://img.makis-life.cn/images/20251110181431336.png?x-oss-process=style/yasuo)

> 强烈建议在使用 Linux 系统时默认使用英文作为首选语言，中文输入法可通过安装 fcitx5 或者 ibus 解决，其实我们也用不上输入法。

1. 一直下一步就可以了

> 如果你是非虚拟机安装，那么还是请注意每一步的意义，清楚每一步的后果。

1. 设置名字和主机名、密码等
   ![](https://img.makis-life.cn/images/20251110181431337.png?x-oss-process=style/yasuo)
   > 密码建议非常使用弱小的密码，因为后续我们将会一遍又一遍地输入，你也不想每次都输入大小写字母数字+特殊符号的密码吧...

下一步，选择时区后点击安装即可。

安装完成后会提示 `重启/继续试用ubuntu`，重启即可进入全新的 ubuntu 系统。

### 重启后安装基本软件

打开终端(Terminal)

```bash
sudo apt update
sudo apt install -y wget curl vim zip unzip tar openssh-server htop lsof net-tools
```

> 这就是 linux 安装软件的方法，apt 是包管理器，还有 pacman, yum 等，不同系统的默认包管理器不同，比如 ArchLinux 使用 pacman

## Ubuntu Server

1. 选择 `Try or install ubuntu`
2. 建议选英文
   ![](https://img.makis-life.cn/images/20251110181431338.png?x-oss-process=style/yasuo)

> 同学，你都敢挑战使用 Server 了，这点英语对你来说小case

1. 然后一直`Enter`
2. 通过`Tab`切换选择，安装 minimized
   ![](https://img.makis-life.cn/images/20251110181431339.png?x-oss-process=style/yasuo)
3. 下一步是网络配置，这一步确保之前选择了[桥接](#network)模式，会发现已经自动帮我们配置好了新的IP。

   ![](https://img.makis-life.cn/images/20251110181431340.png?x-oss-process=style/yasuo)

   > 也可手动分配ip,例如 namenode 是 192.168.1.200/24, dn1 是 201, dn2 是 202, 配置好静态 IP 很方便后续集群搭建。
   > 手动分配 ip 要讲的东西就多了，如果已经上了《计算机网络》就还好，没上的话可以自己上网学习下。

4. 一直下一步，会到选择镜像(mirror)配置，会自动选择镜像站
   ![](https://img.makis-life.cn/images/20251110181431341.png?x-oss-process=style/yasuo)
5. 存储配置也是默认即可
   ![](https://img.makis-life.cn/images/20251110181431342.png?x-oss-process=style/yasuo)

一直下一步，在最后选择`Continue`继续即可。

1. 配置用户名、主机名以及密码
   ![](https://img.makis-life.cn/images/20251110181431343.png?x-oss-process=style/yasuo)

> 密码建议可以使用弱密码，因为后续我们将会<u>一遍又一遍地输入</u>，你也不想每次都输入*大小写字母数字+特殊符号*的密码吧...

1. 一直下一步，选择安装 openssh-server ![](https://img.makis-life.cn/images/20251110181431344.png?x-oss-process=style/yasuo)

   > 忘记勾选也没事，后续 `sudo apt install openssh-server` 就可以了

2. 这一步是问你是否要预装一些服务器应用，我们用不上，后续需要使用也可以手动安装，这一步选择`Done`就开始安装系统了
   ![](https://img.makis-life.cn/images/20251110181431345.png?x-oss-process=style/yasuo)
3. 等待一会后，选择`Reboot Now`，一会会提示你拔出安装媒介，不必操作按Enter，随后即可进入全新的Ubuntu Server
   ![](https://img.makis-life.cn/images/20251110181431346.png?x-oss-process=style/yasuo)
4. 输入用户名以及密码即可登录进入系统
   ![](https://img.makis-life.cn/images/20251110181431347.png?x-oss-process=style/yasuo)

### 设置时区

ubuntuServer 默认使用UTC时区，调回东八区。

```

sudo apt update
sudo apt install -y chrony
sudo systemctl enable chrony
sudo systemctl start chrony
sudo timedatectl set-timezone Asia/Shanghai
```

> 这里的指令，问问 AI 以下关键词什么意思就能看懂了： 1. sudo 2. systemctl (start/stop/enable)

输入date回车，看见和自己主机时间一致即可。

### 安装基本软件

先执行

```bash
sudo apt install -y wget curl vim nano zip unzip tar openssh-server htop
```

到这里，你就已经成功安装并初始化好 Ubuntu Server 了，太棒了同学

使用 ip a 可以看到网络配置，在这里查看 虚拟机 ip 即可，后续需要通过ip进行通信。
