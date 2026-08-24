# 领取 ECS 服务器指南

> 一般云服务都会有试用额度，这里介绍阿里云，如果该方案用不了可以去探索下：腾讯云、华为云、京东云、AMS、googleCloud

## 注册阿里云账号

访问[阿里云-云公开物](https://university.aliyun.com/)

![](https://img.makis-life.cn/article/yunkaitiangong.png?x-oss-process=style/yasuo)

点击之后，选择注册，使用电话号码注册。

## 学生认证

注册成功后刷新页面，再次点击"立即申请"，然后选择个人扫脸认证，一般是支付宝扫码验证
![](https://img.makis-life.cn/article/aftersignin.png?x-oss-process=style/yasuo)

扫脸认证成功后刷新页面，再次点击"立即申请"，如果支付宝没有完成学生认证或者过期的话会出现以下界面
![](https://img.makis-life.cn/article/student.png?x-oss-process=style/yasuo)
![](https://img.makis-life.cn/article/failed.png?x-oss-process=style/yasuo)

认证过程注意确保阿里云的学生认证和支付宝的学生认证是否一致

## 领取优惠券

认证成功后，返回优惠券网页，点击申请就会跳转到下图
![](https://img.makis-life.cn/article/aftersubmit.png?x-oss-process=style/yasuo)

## 购买 ECS 实例

领取成功后，来到这个页面[产品选购](https://university.aliyun.com/buycenter/)
找到这个  
![](https://img.makis-life.cn/article/15.png?x-oss-process=style/yasuo)

按如下选择，如果有广州可以选广州。

> 好像服务器华南的只有深圳，选离自己最近即可，影响不大，就算选华北的也行。

> ![](https://img.makis-life.cn/article/14.png?x-oss-process=style/yasuo)  
> ![](https://img.makis-life.cn/imagesNEW/20260824122015502.png?x-oss-process=style/yasuo)

注意宽带那里，选3M或者5M即可，当然也可以开100M
我们平时说的 1MB 下载速度就是 8M 宽带

然后会出现 `0.8元/GB`, 服务器在中国大陆会有 20GB/月 的免费流量，对于我们实验来说完全够了。

不用担心，就算用超过了，也不会扣你银行卡的钱，只会扣除阿里云账户的钱，欠费后会提醒你。

> 点击立即购买，一路确认就好。

## 配置 ECS 实例

到这一步，点击管理控制台  
![](https://img.makis-life.cn/article/12.png?x-oss-process=style/yasuo)

如果发现没有东西，那就是地域选错了。  
![](https://img.makis-life.cn/article/11.png?x-oss-process=style/yasuo)

然后点击名字进入实例

进入实例后在下方找到"更改宽带"  
如果刚才购买时已经选择了按使用了流量 ，那这里应该就直接显示带宽数值了。

![](https://img.makis-life.cn/article/9.png?x-oss-process=style/yasuo)

![](https://img.makis-life.cn/article/7.png?x-oss-process=style/yasuo)

返回后会多一个公网 IP

![](https://img.makis-life.cn/article/8.png?x-oss-process=style/yasuo)

然后点击"重置密码"

![](https://img.makis-life.cn/article/5.png?x-oss-process=style/yasuo)

输入新密码，点击确认即可

## 开启 CDT

打开 ![页面](https://cdt.console.aliyun.com/overview)

在这里把ECS升级为CDT计费，这样才会使用每月20GB的免费额度
![](https://img.makis-life.cn/imagesNEW/20260824122724158.png?x-oss-process=style/yasuo)

## 远程连接测试

现在测试一下能否用密码远程连接：点击页面右上角的"远程连接">WorkBench 立即登录

这里选择`终端连接`，点击免密登录或者点击终端连接，输入刚刚设置的密码，然后登录  
![](https://img.makis-life.cn/imagesNEW/20260824120504081.png?x-oss-process=style/yasuo)

![](https://img.makis-life.cn/article/4.png?x-oss-process=style/yasuo)

进入如下界面就是登录成功了  
![](https://img.makis-life.cn/article/1.png?x-oss-process=style/yasuo)

### 创建普通用户方便自己远程 ssh，方便后续 vscode 远程连接

现在阿里云的 Workspace 内嵌了 agent, 太幸福了你们，不需要记命令了，中文开头的指令他就会调用agent来恢复和执行。

告诉他

```text
帮我更新包管理器，安装vim,git,openssh-server
```

![](https://img.makis-life.cn/imagesNEW/20260824123632780.png?x-oss-process=style/yasuo)

```text
帮我创建 xxx 用户，密码是 xxx, 添加到sudo组，开启服务器的ssh
```

然后他就会告诉你命令，按 Ctrl+Enter 就可以执行

![](https://img.makis-life.cn/imagesNEW/20260824123136317.png?x-oss-process=style/yasuo)

没接触过 Linux 的同学反正也看不懂，一路 Ctrl+Enter 同意就完事了~

### 开放安全组

回到 ECS 管理界面，打开安全组设置
![](https://img.makis-life.cn/imagesNEW/20260824123833172.png?x-oss-process=style/yasuo)
点击下面唯一的一个安全组

在入方向添加一个规则
![](https://img.makis-life.cn/imagesNEW/20260824124022827.png?x-oss-process=style/yasuo)

> 22 端口是 ssh 专用端口，可以简单理解为远程控制。
> `访问来源` 配置的是允许的ip, 一般建议选择点击后弹出的自动检测到的“我的ip”，但为了方便后续同学们不知道为什么莫名奇妙连不上服务器了（我们设备的公网IP变了，可以问AI“我们手机电脑有公网IP吗？NAT是什么？”来了解这部分）
> 所以选择了 0.0.0.0/0, 这意味着任何设备都可以连接我们的服务器，除了不知道密码而已。但总有人闲着没事爆破你的密码的
> 不过没关系，我们只是课程实验设备，没什么个人隐私和重要文件，就算被跑宽带，也只会欠费0.1元就被阿里云停机了。到时候关闭ssh再重新充一毛钱就行。
> 还是很少会被攻击的，虽然我被攻击过...

接下来可以打开电脑终端（cmd、powershell 都可以）

```bash
ssh 用户名@公网地址
```

![](https://img.makis-life.cn/article/6.png?x-oss-process=style/yasuo)  
输入刚才的密码，输入 yes，就登录成功啦！
