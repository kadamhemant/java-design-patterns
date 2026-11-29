// Client-side progress store: localStorage['dp-progress'] = { [slug]: true }
// Every storage access is wrapped in try/catch (private mode / blocked storage).
// Changes dispatch a `dp-progress-change` event on window so UI updates live.

const KEY = 'dp-progress';
export const EVENT = 'dp-progress-change';
export const TOTAL = 23;

// In-memory fallback if localStorage is unavailable.
let memory: Record<string, boolean> = {};

export function readProgress(): Record<string, boolean> {
  try {
    const raw = localStorage.getItem(KEY);
    if (!raw) return { ...memory };
    const parsed = JSON.parse(raw);
    return parsed && typeof parsed === 'object' ? parsed : {};
  } catch {
    return { ...memory };
  }
}

function writeProgress(data: Record<string, boolean>) {
  memory = { ...data };
  try {
    localStorage.setItem(KEY, JSON.stringify(data));
  } catch {
    /* storage unavailable: keep in-memory only */
  }
  window.dispatchEvent(new CustomEvent(EVENT, { detail: data }));
}

export function isLearned(slug: string): boolean {
  return readProgress()[slug] === true;
}

export function setLearned(slug: string, learned: boolean) {
  const data = readProgress();
  if (learned) data[slug] = true;
  else delete data[slug];
  writeProgress(data);
}

export function toggleLearned(slug: string): boolean {
  const next = !isLearned(slug);
  setLearned(slug, next);
  return next;
}

export function learnedCount(): number {
  return Object.values(readProgress()).filter(Boolean).length;
}

/** Subscribe to changes (same tab via custom event, other tabs via storage event). Fires once immediately. */
export function onProgress(cb: () => void) {
  const storageHandler = (e: StorageEvent) => {
    if (e.key === KEY || e.key === null) cb();
  };
  window.addEventListener(EVENT, cb);
  window.addEventListener('storage', storageHandler);
  cb();
}

/** Forget everything (caller is responsible for confirming with the user). */
export function resetProgress() {
  writeProgress({});
}

/** Slug of the first pattern (in the given order) that is not learned yet, or null if all are learned. */
export function firstUnlearned(orderedSlugs: string[]): string | null {
  const done = readProgress();
  return orderedSlugs.find((s) => done[s] !== true) ?? null;
}
