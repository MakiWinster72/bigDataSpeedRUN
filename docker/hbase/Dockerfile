FROM apache/hadoop:3.5.0

ARG HBASE_VERSION=2.6.6
ARG HBASE_ARCHIVE_URL=https://mirrors.aliyun.com/apache/hbase/${HBASE_VERSION}/hbase-${HBASE_VERSION}-hadoop3-bin.tar.gz

USER root

RUN curl -fL --retry 5 --retry-delay 3 "${HBASE_ARCHIVE_URL}" -o /tmp/hbase.tar.gz \
    && tar -xzf /tmp/hbase.tar.gz -C /opt \
    && mv "/opt/hbase-${HBASE_VERSION}-hadoop3" /opt/hbase \
    && rm /tmp/hbase.tar.gz \
    && mkdir -p /opt/hbase/logs /opt/hbase/pids \
    && chown -R hadoop:users /opt/hbase

ENV HBASE_HOME=/opt/hbase \
    HBASE_CONF_DIR=/opt/hbase/conf \
    PATH=/opt/hbase/bin:${PATH}

# 与常见 Linux 宿主机的 UID/GID 对齐，使 VS Code 能编辑绑定挂载的源码。
RUN userdel ubuntu \
    && groupmod --gid 1000 users \
    && usermod --uid 1000 --gid 1000 --shell /bin/bash hadoop \
    && chown -R hadoop:users /opt/hbase

COPY --chown=hadoop:users hbase-site.xml /opt/hbase/conf/hbase-site.xml
COPY --chown=hadoop:users hbase-env.sh /opt/hbase/conf/hbase-env.sh
COPY --chown=hadoop:users start-hbase-container.sh /usr/local/bin/start-hbase-container.sh

RUN chmod +x /usr/local/bin/start-hbase-container.sh

USER hadoop

ENTRYPOINT ["/usr/local/bin/dumb-init", "--"]
CMD ["/usr/local/bin/start-hbase-container.sh"]
