# 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element

## Idea

- Precompute the length of the non-decreasing run ending at each index and the run starting at each index.
- Try each position as the element to replace, extending the run on either side by one.
- If the neighboring values are ordered, join both runs through the replacement.

## Why It Works

- Outside the replaced position, the chosen subarray must already be non-decreasing, so its two sides cannot exceed the precomputed runs.
- Both sides can be connected exactly when the left neighbor is at most the right neighbor: choose any replacement between them.
- Trying every replacement position also covers the case where no change is needed.

## Edge Cases

- The first and last positions have only one neighboring run.
- A single-element array returns one; equal neighboring values can be joined.

## Complexity

- Time: $O(n)$.
- Space: $O(n)$.

## Tags

- Array
- Dynamic Programming
