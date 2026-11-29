/**
 * Base-path-aware URL helpers. The site is deployed under a sub-path on GitHub
 * Pages (base '/java-design-patterns'), so every internal link must go through
 * `url()`. BASE_URL may or may not end in '/', so we normalise it here.
 */
const BASE = import.meta.env.BASE_URL.replace(/\/+$/, '');

/** url('/patterns/singleton/') -> '/java-design-patterns/patterns/singleton/' */
export function url(path = '/'): string {
  return `${BASE}/${path.replace(/^\/+/, '')}`;
}

/** Remove the base prefix from a pathname: '/java-design-patterns/cheatsheet/' -> '/cheatsheet/' */
export function stripBase(pathname: string): string {
  if (BASE && (pathname === BASE || pathname.startsWith(`${BASE}/`))) {
    pathname = pathname.slice(BASE.length);
  }
  return pathname === '' ? '/' : pathname;
}
