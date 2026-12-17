# 3872. Longest Arithmetic Sequence After Changing At Most One Element

## Idea

- Precompute the longest unchanged arithmetic run ending and starting at each index.
- Try changing every position: it can extend a run on either side, or connect runs on both sides.
- To connect both neighbors, their difference must be even. Half that difference is the required common difference.

## Why It Works

- All elements except the changed one must already form arithmetic runs on their respective sides.
- For an interior replacement, the values immediately around it uniquely determine the common difference and replacement value.
- Extend into a side only when that side's difference matches; otherwise keep just its immediate neighbor. Trying every position covers each possible changed element.

## Edge Cases

- An odd gap between the neighbors cannot be bridged by an integer replacement.
- Replacing an endpoint can extend the existing run beside it by one.
- A run of three can always be formed by changing an endpoint, and an already arithmetic array is also covered.

## Complexity

- Time: $O(n)$.
- Space: $O(n)$.

## Tags

- Array
- Dynamic Programming
- Enumeration
