/// <reference path="../.astro/types.d.ts" />
/// <reference types="astro/client" />

declare module '*.java?raw' {
  const content: string;
  export default content;
}
