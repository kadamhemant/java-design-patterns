# Pattern template (copy Singleton exactly)

Reference implementation: **Singleton**. Every other pattern follows the same file layout, frontmatter and
section order. Replace `singleton` / `creational` below with the new pattern's slug / category.

## File locations

| What | Path |
| --- | --- |
| Java sources | `examples/src/main/java/dp/<category>/<pattern>/` (e.g. `dp/creational/singleton/`) |
| Demo (client) | `examples/src/main/java/dp/<category>/<pattern>/Demo.java` (always named `Demo`, has `main()`) |
| JUnit 5 test | `examples/src/test/java/dp/<category>/<pattern>/<Pattern>Test.java` (e.g. `SingletonTest.java`) |
| Page | `site/src/content/patterns/<slug>.mdx` |

Java package = `dp.<category>.<pattern>`; the pattern folder name is the slug with hyphens removed
(`factory-method` -> `factorymethod`, `chain-of-responsibility` -> `chainofresponsibility`,
`template-method` -> `templatemethod`, `abstract-factory` -> `abstractfactory`).

## Java conventions

- Java 21 features are fine (records, sealed interfaces, switch patterns, text blocks). Keep files small (~20-70 lines) and readable.
- Every file starts with a Javadoc header saying its role: `BEFORE: the problem`, `AFTER: ...`, `Client: ...`, or `Modern Java twist: ...`.
- Provide: a **Before** file (shows the problem without the pattern), the **After** implementation (the pattern; as many files as the pattern needs), a **Demo** whose `main()` prints what happens (before vs after, with clear `===` section headers and `<--` annotations on the surprising line), and optionally a **Modern Java twist** file.
- Use a relatable domain (coffee shop for Decorator, payment gateway for Strategy, document editor for Memento/Command...).
- Test: one JUnit 5 class checking the pattern's key property (Singleton: same instance, also under concurrency). No extra test libraries.
- Run command (identical shape for all patterns):
  `cd examples && mvn -q compile exec:java -Dexec.mainClass=dp.<category>.<pattern>.Demo`
- Verify with `cd examples && mvn -q test`.

## Frontmatter (schema in `site/src/content.config.ts`)

```yaml
---
title: Singleton
slug: singleton              # URL: /patterns/singleton/ ; must match the filename
category: creational         # creational | structural | behavioral
order: 1                     # global learning order 1-23 (see list below)
difficulty: beginner         # beginner | intermediate | advanced
intent: One-sentence GoF intent.
aka: [Single Instance]       # optional
related: [factory-method, abstract-factory, facade]   # optional, slugs
javaPackage: dp.creational.singleton
---
```

Learning order: 1 singleton, 2 factory-method, 3 builder, 4 prototype, 5 abstract-factory, 6 adapter, 7 decorator,
8 facade, 9 proxy, 10 composite, 11 bridge, 12 flyweight, 13 strategy, 14 observer, 15 template-method,
16 command, 17 iterator, 18 state, 19 chain-of-responsibility, 20 mediator, 21 memento, 22 visitor, 23 interpreter.

## MDX body: exactly these H2 sections, in this order

1. `## Intent`
2. `## Problem`
3. `## Solution`
4. `## UML` : `<Mermaid code={`classDiagram ...`} />`; behavioral patterns add a second `<Mermaid>` with a `sequenceDiagram`
5. `## Java code` : `<CodeTabs tabs={[Before, After, Client]} />` (more After tabs are fine)
6. `## Run it` : fenced `bash` block with the exact run command
7. `## Real-world Java usage` : JDK / Spring examples
8. `## Pros / Cons / When not to use` : bold sub-labels **Pros**, **Cons**, **When not to use** with bullet lists
9. `## Modern Java twist` : a second `<CodeTabs>` when there is code (lambdas, records, sealed types, enum...)
10. `## Related patterns` : markdown links like `[Factory Method](/patterns/factory-method/)` (trailing slash)

Do **not** put the "Mark as learned" toggle in MDX: `PatternLayout` adds it (plus header badges, prev/next).

## MDX imports (top of file, right after frontmatter)

```mdx
import Mermaid from '../../components/Mermaid.astro';
import CodeTabs from '../../components/CodeTabs.astro';
import naiveConfig from '../../../../examples/src/main/java/dp/creational/singleton/NaiveConfig.java?raw';
```

- The MDX file lives at `site/src/content/patterns/`, so the Java root is `../../../../examples/...`.
- Always end the import with `?raw` (Vite returns the file as a string). `src/env.d.ts` types `*.java?raw`.
- `vite.server.fs.allow` in `astro.config.mjs` lets dev mode read `../examples`.
- Import every Java file shown on the page; never paste Java into the MDX, so site and code cannot drift.

## Components

- `<Mermaid code={`...`} caption="..." />` : source in a template literal; rendered client-side, theme aware. Avoid backticks and `${` inside the diagram.
- `<CodeTabs tabs={[{ label, filename, code, lang? }]} />` : `lang` defaults to `java`. Highlighted at build time (Shiki, light + dark).
- In MDX, wrap `{`/`}` in plain prose carefully (MDX treats them as expressions); put code in backticks.

## Checklist for a new pattern

1. Java files + `Demo` + test in `examples/`; `mvn -q test` passes and the run command prints sensible output.
2. `<slug>.mdx` with frontmatter and all 10 sections; `cd site && npm run build` passes.
3. `related` slugs and the links in "Related patterns" point to real slugs (or will exist by the end of the build-out).
