import { defineConfig } from 'astro/config';
import mdx from '@astrojs/mdx';
import { fileURLToPath } from 'node:url';

// Repo root (parent of site/) so dev mode can read ../examples via `?raw` imports.
const repoRoot = fileURLToPath(new URL('..', import.meta.url));

const base = '/java-design-patterns';

// Prefix root-relative links in Markdown/MDX content (e.g. `[Visitor](/patterns/visitor/)`)
// with the deploy base path. Skips protocol-relative (`//host`) and already-prefixed links.
function rehypeBaseLinks() {
  const prefix = (v) =>
    typeof v === 'string' && v.startsWith('/') && !v.startsWith('//') && v !== base && !v.startsWith(`${base}/`)
      ? base + v
      : v;
  const walk = (node) => {
    if (node.type === 'element' && node.tagName === 'a' && node.properties) {
      node.properties.href = prefix(node.properties.href);
    }
    // raw JSX in MDX: <a href="/..."> (mdxJsxFlowElement / mdxJsxTextElement)
    if ((node.type === 'mdxJsxFlowElement' || node.type === 'mdxJsxTextElement') && node.name === 'a') {
      for (const attr of node.attributes ?? []) {
        if (attr.name === 'href' && typeof attr.value === 'string') attr.value = prefix(attr.value);
      }
    }
    node.children?.forEach(walk);
  };
  return (tree) => walk(tree);
}

export default defineConfig({
  site: 'https://kadamhemant.github.io',
  base,
  trailingSlash: 'always',
  integrations: [mdx()],
  markdown: {
    rehypePlugins: [rehypeBaseLinks],
    shikiConfig: {
      themes: { light: 'github-light', dark: 'github-dark' },
      defaultColor: false,
    },
  },
  vite: {
    // mermaid is lazy-loaded and large by nature
    build: { chunkSizeWarningLimit: 1500 },
    server: {
      fs: { allow: [repoRoot] },
    },
  },
});
