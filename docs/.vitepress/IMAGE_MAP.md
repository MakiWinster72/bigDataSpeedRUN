# 图片映射配置

仓库中的图片统一放在 `docs/public/images/`，Markdown 使用本地地址：

```markdown
![Hadoop](/images/lab1/hadoop.png)
```

在 `image-map.json` 中将本地地址映射到图床上的相对路径：

```json
{
  "/images/lab1/hadoop.png": "uploads/lab1/hadoop.png"
}
```

生产环境按 Vite 规范在项目根目录创建 `.env.production.local`（该文件已被 Git 忽略）：

```dotenv
IMAGE_CDN_BASE=https://img.example.com
```

然后正常构建：

```bash
npm run docs:build
```

需要提交公共配置时，也可以改用 `.env.production`；本地开发环境则使用 `.env.local` 或 `.env.development.local`。

最终生成的图片地址为：

```text
https://img.example.com/uploads/lab1/hadoop.png
```

未设置 `IMAGE_CDN_BASE` 或映射表中没有对应条目时，保留 Markdown 原始地址，因此本地开发仍会读取仓库中的图片。
