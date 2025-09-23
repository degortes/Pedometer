export interface arestepPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
