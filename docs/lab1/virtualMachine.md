# 本教程使用Ubuntu26.04 LTS

系统镜像文件可前往清华镜像源页面下载: [ubuntu](https://mirrors.tuna.tsinghua.edu.cn/ubuntu-releases/)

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

> 这一步为了让虚拟机有独立ip,后续需要通过ip进行通信。注意校园网似乎不支持桥接模式，可以让电脑连接手机热点

<div id="network"></div>

![Pasted image 20251209231010](https://img.makis-life.cn//images/20251210071449587.png?x-oss-process=style/yasuo)

7. 点击关闭，然后完成

> [!info]
>
> 请选择:
> [安装Ubuntu桌面版](<#Ubuntu Desktop>)
> [安装Ubuntu服务器版(无图形界面)](<#Ubuntu Server>)
> 
> 其实即使安装桌面版，我们后续也只是用终端，和服务器版没区别。不过桌面版看起来没那么“高深”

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
   ![](https://img.makis-life.cn/images/20251110181431334.png?x-oss-process=style/yasuo)
   > [!info]
   > 该模式下虚拟机拥有独立的IP,只有这样，主机以及各虚拟机之间才能通过ip地址进行通信。
   > **注意校园网似乎不支持桥接模式**,如果发现桥接模式无法上网，可以使用手机热点或者路由器。

点击确定。
启动虚拟机。

如果无法启动，请搜索“电脑型号+进入BIOS”以及“电脑型号+启用虚拟化“

> [!info]
>
> 请选择:
> [安装Ubuntu桌面版](<#Ubuntu Desktop>)
> [安装Ubuntu服务器版(无图形界面)](<#Ubuntu Server>)

## Ubuntu Desktop

<div id="ubuntudesktop"></div>

1. 点击try or install ubuntu
   ![](https://img.makis-life.cn/images/20251110181431335.png?x-oss-process=style/yasuo)

2. 建议选英文
   ![](https://img.makis-life.cn/images/20251110181431336.png?x-oss-process=style/yasuo)

> 强烈建议在使用 Linux 系统时默认使用英文作为首选语言，中文输入法可通过安装 fcitx5 或者 ibus 解决。

3. 一直下一步就可以了

> 如果你是非虚拟机安装，那么还是请注意每一步的意义，清楚每一步的后果。

4. 设置名字和主机名、密码等
   ![](https://img.makis-life.cn/images/20251110181431337.png?x-oss-process=style/yasuo)
   > 密码建议非常弱小的密码，因为后续我们将会一遍又一遍地频繁输入，你也不想每次都输入大小写字母数字+特殊符号的密码吧...
   > 可选取消勾选`Require my password to log in`，方便。

下一步，选择时区后点击安装即可。

安装完成后会提示`重启/继续试用ubuntu`，重启即可进入全新的ubuntu系统。

### 重启后安装基本软件

打开终端(Terminal)

```bash
sudo apt update
sudo apt install -y wget curl vim zip unzip tar openssh-server htop lsof net-tools
```

> 这就是 linux 安装软件的方法，apt 是包管理器，还有pacman,yum等，不同系统的默认包管理器不同，比如 ArchLinux 使用 pacman

## Ubuntu Server

1. 选择`Try or install ubuntu`
2. 建议选英文
   ![](https://img.makis-life.cn/images/20251110181431338.png?x-oss-process=style/yasuo)

> 建议在使用 Linux 系统时默认使用英文作为首选语言，中文输入法可通过安装 fcitx5 或者 ibus 解决。

3. 然后一直`Enter`
4. 通过`Tab`切换选择，安装 minimized
   ![](https://img.makis-life.cn/images/20251110181431339.png?x-oss-process=style/yasuo)
5. 下一步是网络配置，这一步确保之前选择了[桥接](#network)模式，会发现已经自动帮我们配置好了新的IP。

   ![](https://img.makis-life.cn/images/20251110181431340.png?x-oss-process=style/yasuo)

   > 也可手动分配ip,例如 namenode 是 192.168.1.200/24, dn1 是 201, dn2 是 202

4. 一直下一步，会到选择镜像(mirror)配置，会自动选择镜像站
   ![](https://img.makis-life.cn/images/20251110181431341.png?x-oss-process=style/yasuo)
5. 存储配置也是默认即可
   ![](https://img.makis-life.cn/images/20251110181431342.png?x-oss-process=style/yasuo)

一直下一步，在最后选择`Continue`继续即可。

6. 配置用户名、主机名以及密码
   ![](https://img.makis-life.cn/images/20251110181431343.png?x-oss-process=style/yasuo)

> 密码建议可以使用弱密码，因为后续我们将会<u>一遍又一遍地频繁输入</u>，你也不想每次都输入*大小写字母数字+特殊符号*的密码吧...

7. 一直下一步，选择安装openssh-server ![](https://img.makis-life.cn/images/20251110181431344.png?x-oss-process=style/yasuo)

   > 忘记勾选也没事，后续sudo apt install openssh-server就可以了

8. 这一步是问你是否要预装一些服务器应用，我们用不上，后续需要使用也可以手动安装，这一步选择`Done`就开始安装系统了
   ![](https://img.makis-life.cn/images/20251110181431345.png?x-oss-process=style/yasuo)
9. 等待一会后，选择`Reboot Now`，一会会提示你拔出安装媒介，不必操作按Enter，随后即可进入全新的Ubuntu Server
   ![](https://img.makis-life.cn/images/20251110181431346.png?x-oss-process=style/yasuo)
10. 输入用户名以及密码即可登录进入系统
   ![](https://img.makis-life.cn/images/20251110181431347.png?x-oss-process=style/yasuo)

> [!warning]
> 如果你选的是云服务器请勿展示sshkey

### 设置时区

ubuntuserver 默认使用UTC时区，调回东八区。

```
sudo apt install -y chrony
sudo systemctl enable chrony
sudo systemctl start chrony
sudo timedatectl set-timezone Asia/Shanghai
```

输入date回车，看见和自己主机时间一致即可。

### 安装基本软件

先执行

```bash
sudo apt update
```

```bash
sudo apt install -y wget curl vim nano zip unzip tar openssh-server htop lsof build-essential sshpass
```

### (可选)Server配置无密码登录

执行

```bash
sudo systemctl edit getty@tty1.service
```

输入
![](https://img.makis-life.cn/images/20251110181431348.png?x-oss-process=style/yasuo)

> 这里user是用户名
> 在nano中，按Ctrl+x,输入Y,回车，即可保存并退出

重新加载systemd

```bash
sudo systemctl daemon-reexec
sudo systemctl daemon-reload
sudo systemctl restart getty@tty1.service
```
