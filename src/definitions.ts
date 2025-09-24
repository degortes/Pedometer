export interface arestepPlugin {
    start(): Promise<void>;
    stop(): Promise<void>;
    getTotal(): Promise<{ steps: number }>;
    addListener(
        eventName: 'stepUpdate',
        listenerFunc: (data: { steps: number }) => void,
    ): Promise<{ remove: () => void }>;
}
