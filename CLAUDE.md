# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a VitePress-based documentation site for a Big Data course tutorial, covering Hadoop, HDFS, HBase, databases, MapReduce, and cluster setup. The site is written in Chinese (Simplified).

## Tech Stack

- **Framework**: VitePress 2.x (Vue 3 + Vite static site generator for Markdown)
- **Plugins**: markdown-it-task-lists, medium-zoom (image zoom)
- **Language**: zh-CN
- **Output**: Built to `./bigdata/` directory, served from base path `/bigdata/`

## Development Commands

```bash
npm install          # Install dependencies
npm run docs:dev     # Start dev server at http://localhost:5173
npm run docs:build  # Build to docs/.vitepress/dist
npm run docs:preview # Preview production build
```

## Architecture

```
docs/
├── .vitepress/
│   ├── config.mts          # Main VitePress config (nav, sidebar, markdown plugins)
│   ├── theme/
│   │   ├── index.ts        # Theme entry
│   │   ├── custom.css      # Custom styles
│   │   ├── components/     # Vue components (ImageZoom.vue)
│   │   └── fonts/          # Hurmit Nerd Font Mono (hm-m.woff2)
│   └── cache/              # Dev server cache (ignored in git)
├── lab1/  # Hadoop - VM setup, installation, pseudo-distributed, fully distributed
├── lab2/  # HDFS - Java and Python APIs
├── lab3/  # HBase - Installation, Java and Python APIs
├── lab4/  # Database/NoSQL - RDS MySQL, SQL comparison
├── lab5/  # MapReduce - Python and Java implementations
├── other/ # Shell scripts, file transfer, ECS/RDS guides
├── assets/ # Images used in docs
├── public/ # Static assets (favicons, etc.)
├── index.md    # Home page (hero layout with feature cards)
├── quickstart.md
├── resources.md
└── ClusterNote.md
```

## Key Implementation Details

- **Task lists**: Enabled via `markdown-it-task-lists` plugin
- **Image lazy loading**: VitePress built-in (`markdown.image.lazyLoading: true`)
- **Ignore dead links**: `ignoreDeadLinks: true` in config
