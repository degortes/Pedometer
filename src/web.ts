import { WebPlugin } from '@capacitor/core';

import type { arestepPlugin } from './definitions';

export class arestepWeb extends WebPlugin implements arestepPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
