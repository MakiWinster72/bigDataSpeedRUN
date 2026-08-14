# Repository Guidelines

## Project Structure & Module Organization

This repository is a Chinese-language VitePress site for Big Data Technology Principles labs. Authoring content lives in `docs/`:

- `docs/index.md`, `quickstart.md`, and `resources.md` are top-level site pages.
- `docs/lab1/` through `docs/lab5/` contain the five lab guides.
- `docs/other/` holds supplementary setup and operations notes; `docs/photowallDocs/` is supporting project documentation.
- `docs/.vitepress/config.mts` defines navigation, sidebar entries, site metadata, and build settings. Theme code is in `docs/.vitepress/theme/`.
- Put images and other static files in `docs/public/` (referenced from `/`) or `docs/assets/` when they belong with documentation assets.

Keep new pages in the appropriate topic directory and add them to the sidebar in `config.mts` so they are discoverable.

## Build, Test, and Development Commands

Install dependencies with `npm install`.

- `npm run docs:dev` starts the VitePress server on all interfaces; open the printed local URL (normally port 5173).
- `npm run docs:build` generates the production site in `docs/bigdata/`. Run this before submitting documentation or theme changes.
- `npm run docs:preview` serves an already-built site for a final browser check.

There is no dedicated unit-test or lint script. Treat a successful production build and manual checks of changed pages, links, code fences, and images as the required validation.

## Coding Style & Naming Conventions

Write Markdown content in Chinese, following the surrounding page’s terminology and heading depth. Use descriptive ATX headings, fenced code blocks with a language tag where possible (for example, `bash` or `xml`), and repository-relative links. Preserve existing filename casing when editing; name new Markdown files descriptively, such as `hadoopInstall.md` or `SQLcompare.md`, and update matching VitePress links without the `.md` suffix.

For TypeScript and CSS, follow the existing formatting: two-space indentation, semicolons, and double-quoted strings in `config.mts`. Avoid unrelated reformatting.

## Commit & Pull Request Guidelines

Recent history uses short, imperative subjects, often with a scope: `docs: CLAUDE`, `fix: 清理样式`, `update: index.md`, and `add: README.docx/pdf/mp4`. Use this pattern when practical: `<type>: <concise summary>`; common types are `docs`, `fix`, `update`, `add`, and `opti`.

Keep each commit focused. Pull requests should state the pages/configuration changed, link any relevant issue, and include screenshots for visible layout or theme changes. Confirm `npm run docs:build` in the PR description.
