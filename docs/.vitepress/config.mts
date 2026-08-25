import { defineConfig } from "vitepress";
import taskLists from "markdown-it-task-lists";

// https://vitepress.dev/reference/site-config
export default defineConfig({
  outDir: "./bigdata/",
  markdown: {
    breaks: true,
    config: (md) => {
      md.use(taskLists);
    },
    image: {
      lazyLoading: true,
    },
  },

  lang: "zh-CN",
  title: "大数据技术原理",
  description: "Hadoop · HDFS · HBase · DataBase · MapReduce",
  base: "/bigdata/",
  ignoreDeadLinks: true,

  themeConfig: {
    logo: "/favicons.svg",
    siteTitle: "Big Data",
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
          { text: "完全分布式", link: "/lab1/Cluster" },
        ],
      },
      {
        text: "实验二：HDFS",
        items: [
          { text: "HDFS Java", link: "/lab2/java" },
          { text: "HDFS Python", link: "/lab2/python" },
        ],
      },
      {
        text: "实验三：HBase",
        items: [
          { text: "HBase 安装", link: "/lab3/hbaseInstall" },
          { text: "HBase Java", link: "/lab3/java" },
          { text: "HBase Python", link: "/lab3/python" },
        ],
      },
      {
        text: "实验四：数据库与 NoSQL",
        items: [
          { text: "RDS for MySQL", link: "/lab4/RDS" },
          { text: "SQL 对比", link: "/lab4/SQLcompare" },
        ],
      },
      {
        text: "实验五：MapReduce",
        items: [
          { text: "MapReduce Python", link: "/lab5/python" },
          { text: "MapReduce Java", link: "/lab5/java" },
        ],
      },
      {
        text: "集群搭建实验报告",
        link: "/ClusterNote",
      },
      {
        text: "其他资料",
        items: [
          { text: "实验前基础知识", link: "/other/preKnowages" },
          { text: "资源下载", link: "/resources" },
          { text: "sh脚本一键安装", link: "/other/shell" },
          { text: "共享文件夹", link: "/lab1/sharedFolder" },
          { text: "更多文件传输方式", link: "/other/otherWaysTransferFileToVM" },
          { text: "领取ECS", link: "/other/freeECS" },
          { text: "领取RDS", link: "/other/freeRDS" },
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
});
