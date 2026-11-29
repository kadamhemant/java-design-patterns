# Java Design Patterns (GoF)

A local learning site for all 23 Gang of Four design patterns in Java, backed by runnable code.

- **`site/`**: an [Astro](https://astro.build) + MDX website. One page per pattern (problem, solution, UML, Java code, real-world JDK usage, pros/cons, modern Java twist), plus a roadmap with progress tracking, a cheatsheet and a "compare patterns" page.
- **`examples/`**: a Maven project (Java 21, JUnit 5) with a Before / After / Demo / test for every pattern. The site imports these files directly (`?raw`), so the page and the code can never drift apart.

## Live site

https://kadamhemant.github.io/java-design-patterns/

It is deployed to GitHub Pages as a project page (base path `/java-design-patterns/`) by `.github/workflows/deploy.yml` on every push to `main`. In the repo settings, set Pages > Source to "GitHub Actions".

## Run the site

Requires Node 20+.

```bash
cd site
npm install
npm run dev        # http://localhost:4321/java-design-patterns/
```

Because the site is built for the `/java-design-patterns/` base path, local dev and preview also serve under that path (not at `/`). All internal links go through `site/src/lib/url.ts`; root-relative links in MDX content are prefixed automatically by a rehype plugin in `site/astro.config.mjs`.

Other commands: `npm run build` (static output in `site/dist`, 30 pages) and `npm run preview` (serve the build).

Progress ("Mark as learned") is stored in your browser's localStorage only. You can reset it from the home page.

## Run the examples

Requires JDK 21+ and Maven.

```bash
cd examples
mvn test           # runs all JUnit 5 tests (one class per pattern)
```

Run a pattern's demo (same command shape for every pattern):

```bash
mvn -q compile exec:java -Dexec.mainClass=dp.<category>.<pattern>.Demo
# e.g.
mvn -q compile exec:java -Dexec.mainClass=dp.creational.singleton.Demo
mvn -q compile exec:java -Dexec.mainClass=dp.behavioral.strategy.Demo
```

The package folder name is the pattern slug without hyphens (`factory-method` becomes `factorymethod`, `chain-of-responsibility` becomes `chainofresponsibility`). The exact command is also printed on each pattern page under "Run it".

## Folder layout

```
Java DP/
├── README.md
├── examples/                         Maven project
│   ├── pom.xml
│   └── src/
│       ├── main/java/dp/<category>/<pattern>/   Before*, After*, Demo.java, optional "modern Java" file
│       └── test/java/dp/<category>/<pattern>/   <Pattern>Test.java (JUnit 5)
└── site/                             Astro site
    ├── PATTERN_TEMPLATE.md           how a pattern page is structured
    ├── astro.config.mjs
    └── src/
        ├── content/patterns/*.mdx    the 23 pattern pages (frontmatter + sections)
        ├── content.config.ts         frontmatter schema
        ├── components/               CodeTabs, Mermaid, Sidebar, ProgressBar, ProgressToggle
        ├── layouts/                  BaseLayout (header/sidebar), PatternLayout (badges, prev/next)
        ├── lib/                      patterns.ts (collection helpers), cheatsheet.ts (JDK example per pattern)
        ├── scripts/progress.ts       localStorage progress store
        ├── pages/                    index (roadmap), cheatsheet, compare, 404, category/, patterns/
        └── styles/global.css
```

Categories: `creational` (5 patterns), `structural` (7), `behavioral` (11).

## Add a new pattern (or edit an existing one)

Follow [`site/PATTERN_TEMPLATE.md`](site/PATTERN_TEMPLATE.md). In short:

1. Add Java under `examples/src/main/java/dp/<category>/<pattern>/` (Before, After, `Demo` with `main()`) and a JUnit 5 test under `examples/src/test/java/...`. Verify with `cd examples && mvn -q test`.
2. Add `site/src/content/patterns/<slug>.mdx` with the frontmatter and the fixed H2 sections from the template; import the Java files with `?raw` rather than pasting code.
3. For the cheatsheet, add a one-line JDK example for the slug in `site/src/lib/cheatsheet.ts`.
4. `cd site && npm run build` to check everything resolves. If the total number of patterns changes, update `TOTAL_PATTERNS` in `src/lib/patterns.ts` and `TOTAL` in `src/scripts/progress.ts`, and the hard-coded 23 in `ProgressBar.astro`.
