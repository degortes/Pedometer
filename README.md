# capacitor-arestep

test

## Install

```bash
npm install capacitor-arestep
npx cap sync
```

## API

<docgen-index>

* [`start()`](#start)
* [`stop()`](#stop)
* [`getTotal()`](#gettotal)
* [`addListener('stepUpdate', ...)`](#addlistenerstepupdate-)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### start()

```typescript
start() => Promise<void>
```

--------------------


### stop()

```typescript
stop() => Promise<void>
```

--------------------


### getTotal()

```typescript
getTotal() => Promise<{ steps: number; }>
```

**Returns:** <code>Promise&lt;{ steps: number; }&gt;</code>

--------------------


### addListener('stepUpdate', ...)

```typescript
addListener(eventName: 'stepUpdate', listenerFunc: (data: { steps: number; }) => void) => Promise<{ remove: () => void; }>
```

| Param              | Type                                               |
| ------------------ | -------------------------------------------------- |
| **`eventName`**    | <code>'stepUpdate'</code>                          |
| **`listenerFunc`** | <code>(data: { steps: number; }) =&gt; void</code> |

**Returns:** <code>Promise&lt;{ remove: () =&gt; void; }&gt;</code>

--------------------

</docgen-api>
