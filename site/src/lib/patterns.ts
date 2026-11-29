import { getCollection, type CollectionEntry } from 'astro:content';

export type Pattern = CollectionEntry<'patterns'>;
export type Category = 'creational' | 'structural' | 'behavioral';

export const CATEGORIES: { id: Category; label: string; blurb: string }[] = [
  { id: 'creational', label: 'Creational', blurb: 'How objects get created, without hard-wiring the concrete class.' },
  { id: 'structural', label: 'Structural', blurb: 'How classes and objects are composed into larger structures.' },
  { id: 'behavioral', label: 'Behavioral', blurb: 'How objects communicate and share responsibility.' },
];

export const TOTAL_PATTERNS = 23;

/** All patterns sorted by global learning `order`. */
export async function getSortedPatterns(): Promise<Pattern[]> {
  const all = await getCollection('patterns');
  return all.sort((a, b) => a.data.order - b.data.order);
}

export function groupByCategory(patterns: Pattern[]) {
  return CATEGORIES.map((c) => ({ ...c, patterns: patterns.filter((p) => p.data.category === c.id) }));
}

/** Resolve `related` slugs against the collection; unknown slugs come back with `exists: false` (render as plain text). */
export function resolveRelated(slugs: string[] | undefined, all: Pattern[]) {
  const bySlug = new Map(all.map((p) => [p.data.slug, p]));
  return (slugs ?? []).map((slug) => {
    const hit = bySlug.get(slug);
    return { slug, title: hit?.data.title ?? slug, exists: Boolean(hit) };
  });
}
