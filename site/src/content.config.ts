import { defineCollection, z } from 'astro:content';
import { glob } from 'astro/loaders';

const patterns = defineCollection({
  loader: glob({ pattern: '**/*.mdx', base: './src/content/patterns' }),
  schema: z.object({
    title: z.string(),
    slug: z.string(),
    category: z.enum(['creational', 'structural', 'behavioral']),
    order: z.number().int().min(1).max(23),
    difficulty: z.enum(['beginner', 'intermediate', 'advanced']),
    intent: z.string(),
    aka: z.array(z.string()).optional(),
    related: z.array(z.string()).optional(),
    javaPackage: z.string(),
  }),
});

export const collections = { patterns };
