import { registerPlugin } from '@capacitor/core';

import type { arestepPlugin } from './definitions';

const arestep = registerPlugin<arestepPlugin>('arestep', {

});

export * from './definitions';
export { arestep };
