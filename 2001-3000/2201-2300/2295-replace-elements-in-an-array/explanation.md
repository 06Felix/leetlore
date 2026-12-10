# 2295. Replace Elements in an Array

## Idea

- Store the current index of each value in a hash map.
- For each operation, look up and remove the old value, replace it in `nums`, and record the new value at the same index.

## Why It Works

- Values are distinct, so every current value has exactly one index.
- Each operation changes a value but not its position. Updating the map at that position keeps it correct for the next operation.
- After all operations, the modified input array contains the required result.

## Edge Cases

- A value removed earlier can be introduced again later; its new map entry records the correct current position.
- A newly introduced value can be replaced by the next operation.

## Complexity

- Time: $O(n + m)$ on average, where $n$ is the array length and $m$ is the number of operations.
- Space: $O(n)$ for the value-to-index map.

## Tags

- Array
- Hash Table
- Simulation
