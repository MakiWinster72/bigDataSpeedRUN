import { readFileSync } from "node:fs";
import { fileURLToPath } from "node:url";
import { loadEnv } from "vite";
import { defineConfig } from "vitepress";
import taskLists from "markdown-it-task-lists";

const loadImageMap = (): Record<string, string> => {
  try {
    const content = readFileSync(
      fileURLToPath(new URL("./image-map.json", import.meta.url)),
      "utf-8",
    );
    return JSON.parse(content) as Record<string, string>;
  } catch (error) {
    console.warn("无法读取图片映射文件，将使用 Markdown 中的原始地址。", error);
    return {};
  }
};

const imageMap = loadImageMap();

// https://vitepress.dev/reference/site-config
export default defineConfig(({ mode }) => {
  const imageCdnBase = loadEnv(mode, process.cwd(), "").IMAGE_CDN_BASE?.replace(
    /\/$/,
    "",
  );
  const resolveImageUrl = (src: string) => {
    if (!imageCdnBase || !(src in imageMap)) {
      return src;
    }

    const mappedPath = imageMap[src];
    return `${imageCdnBase}/${mappedPath.replace(/^\//, "")}`;
  };

  return {
    outDir: "./bigdata/",
    markdown: {
      breaks: true,
      config: (md) => {
        md.use(taskLists);

        const defaultImageRenderer = md.renderer.rules.image;
        md.renderer.rules.image = (tokens, index, options, env, self) => {
          const token = tokens[index];
          const srcIndex = token.attrIndex("src");

          if (srcIndex >= 0 && token.attrs) {
            token.attrs[srcIndex][1] = resolveImageUrl(
              token.attrs[srcIndex][1],
            );
          }

          return defaultImageRenderer
            ? defaultImageRenderer(tokens, index, options, env, self)
            : self.renderToken(tokens, index, options);
        };
      },
      image: {
        lazyLoading: true,
      },
    },

    lang: "zh-CN",
    title: "大数据技术原理",
    description: "Hadoop · HDFS · HBase · DataBase · MapReduce",
    base: "/bigdata/",
    ignoreDeadLinks: false,

    themeConfig: {
      siteTitle: "大数据技术原理",
      outline: {
        level: [2, 3],
      },
      nav: [
        { text: "首页", link: "/" },
        { text: "资源", link: "/resources" },
      ],

      sidebar: [
        {
          text: "开始",
          link: "/quickstart",
        },
        {
          text: "实验一：虚拟机环境",
          items: [
            { text: "虚拟机配置", link: "/lab1/virtualMachine" },
            { text: "Hadoop 安装", link: "/lab1/hadoopInstall" },
            { text: "伪分布式模式", link: "/lab1/PseudoDistributed" },
          ],
        },
        {
          text: "实验二：HDFS",
          items: [
            { text: "HDFS Java", link: "/lab2/java" },
            { text: "Docker", link: "/lab2/lab2-docker" },
          ],
        },
        {
          text: "实验三：HBase",
          items: [
            { text: "HBase 环境", link: "/lab3/hbaseInstall" },
            { text: "HBase Java", link: "/lab3/java" },
            { text: "Docker", link: "/lab3/lab3-docker" },
          ],
        },
        {
          text: "实验四：数据库与 NoSQL",
          items: [
            { text: "RDS for MySQL", link: "/lab4/RDS" },
            { text: "SQL 对比", link: "/lab4/SQLcompare" },
            { text: "Ubuntu 安装 MySQL", link: "/lab4/InstallMysqlInUbuntu" },
            { text: "Docker", link: "/lab4/lab4-docker" },
          ],
        },
        {
          text: "实验五：MapReduce",
          items: [
            { text: "MapReduce Java", link: "/lab5/java" },
            { text: "Docker", link: "/lab5/lab5-docker" },
          ],
        },
        {
          text: "最终集群实验",
          items: [
            { text: "集群搭建实验报告", link: "/ClusterNote" },
            { text: "Docker", link: "/ClusterDocker" },
          ],
        },
        {
          text: "其他资料",
          items: [
            {
              text: "向Linux主机传输文件",
              link: "/other/otherWaysTransferFileToVM",
            },
            { text: "VS Code 远程连接", link: "/other/vscodessh" },
            { text: "开启 SSH", link: "/other/enableSSH" },
            { text: "允许 Root 登录", link: "/other/allowRootLogin" },
            { text: "资源下载", link: "/resources" },
            { text: "试用ECS", link: "/other/freeECS" },
            { text: "试用RDS", link: "/other/freeRDS" },
          ],
        },
      ],

      socialLinks: [
        {
          icon: "github",
          link: "https://github.com/MakiWinster72/bigDataSpeedRUN",
        },
      ],
    },
  };
});
