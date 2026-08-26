# Windows Docker Desktop 配置中国大陆镜像加速

本项目使用的 Docker Hub Registry Mirror：

```text
https://dockerproxy.net
```

## 前提条件

1. 安装并启动 Docker Desktop。
2. 切换到 **Linux containers**。本项目的 `apache/hadoop:3.5.0` 是 Linux 镜像，不能使用 Windows containers 模式运行。
3. 确认 Docker Desktop 后端正常运行（通常使用 WSL 2）。

## 配置步骤

1. 打开 Docker Desktop。
2. 点击右上角齿轮，进入 **Settings**。
3. 打开 **Docker Engine**。
4. 在现有 JSON 配置中加入 `registry-mirrors`，不要删除其他已有字段：

```json
{
  "registry-mirrors": ["https://dockerproxy.net"]
}
```

如果页面中已经存在其他配置，应进行合并。例如：

```json
{
  "features": {
    "buildkit": true
  },
  "registry-mirrors": ["https://dockerproxy.net"]
}
```

1. 点击 **Apply & restart**。
2. 等待 Docker Desktop 重启完成。
