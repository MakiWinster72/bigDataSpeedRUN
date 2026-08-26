FROM apache/hadoop:3.5.0

USER root

# 与常见 Linux 宿主机的 UID/GID 对齐，使 VS Code 能编辑绑定挂载的源码。
RUN userdel ubuntu \
    && groupmod --gid 1000 users \
    && usermod --uid 1000 --gid 1000 --shell /bin/bash hadoop

COPY hadoop-entrypoint.sh /usr/local/bin/hadoop-entrypoint.sh
RUN chmod +x /usr/local/bin/hadoop-entrypoint.sh

# Dev Containers 连接运行中的容器时使用 hadoop 用户，而不是入口脚本所需的 root。
LABEL devcontainer.metadata='[{"remoteUser":"hadoop"}]'

ENTRYPOINT ["/usr/local/bin/hadoop-entrypoint.sh"]
