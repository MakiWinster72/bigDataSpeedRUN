# Repository Guidelines

## Project Structure & Module Organization

This repository publishes a Chinese-language VitePress guide for big-data labs. Author documentation in `docs/`: `index.md` is the home page, `quickstart.md` introduces setup, and `lab1/` through `lab5/` group experiment instructions. Shared supplementary material belongs in `docs/other/`; downloadable links and references are maintained in `docs/resources.md`. Static assets go in `docs/public/` and are referenced from the site root, for example `/favicons.svg`.

Site navigation, metadata, Markdown plugins, and output settings live in `docs/.vitepress/config.mts`. Theme extensions belong in `docs/.vitepress/theme/`. Root-level `README.md` provides the repository overview; generated or alternate README formats should remain consistent with it.

## Build, Test, and Development Commands

- `npm install` installs VitePress and the Markdown task-list plugin.
- `npm run docs:dev` starts the documentation server on all interfaces; open `http://localhost:5173`.
- `npm run docs:build` generates the production site and catches Markdown/configuration build failures.
- `npm run docs:preview` serves the built site for final local review.

Run commands from the repository root. Do not commit generated output from `docs/bigdata/` unless a deployment workflow explicitly requires it.

## Coding Style & Naming Conventions

Keep Markdown concise and instructional. Use ATX headings (`## Heading`), fenced code blocks with language tags, and repository-relative links. Match the surrounding document language and terminology. Preserve the existing lab naming pattern (`docs/labN/topic.md`); use descriptive camelCase filenames where that convention already applies.

For TypeScript configuration, use two-space indentation, double quotes, semicolons, and trailing commas, matching `config.mts`. Keep navigation changes synchronized with added, renamed, or removed pages.

## Testing Guidelines

There is currently no automated test suite or coverage requirement. Before submitting, run `npm run docs:build`, then use `npm run docs:preview` to inspect navigation, code blocks, images, and internal links. New pages should be reachable through the sidebar or an intentional cross-link.

## Commit & Pull Request Guidelines

Recent history uses short, focused subjects, sometimes with prefixes such as `docs:` or `fix:`. Prefer an imperative summary like `docs: update HBase setup steps`, and keep unrelated changes in separate commits.

Pull requests should explain the affected lab or page, summarize user-visible changes, and report build verification. Link related issues when available. Include screenshots for navigation, styling, or rendered-layout changes, and call out version updates to Hadoop ecosystem tools.
