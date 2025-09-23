import { registerPlugin } from '@capacitor/core';

import type { arestepPlugin } from './definitions';

const arestep = registerPlugin<arestepPlugin>('arestep', {
  web: () => import('./web').then((m) => new m.arestepWeb()),
});

export * from './definitions';
export { arestep };
