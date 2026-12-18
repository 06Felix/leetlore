# 3500. Minimum Cost to Divide Array Into Subarrays

## Idea

- Build prefix sums of `nums` and `cost` for constant-time segment sums.
- Let `dp[i]` be the minimum contribution from partitions of the suffix starting at `i`.
- Try every endpoint for the first subarray of that suffix, then add the best cost for the remaining suffix.

## Why It Works

- Each subarray starting at `i` increases the segment number of every element at or after `i` by one. Its contribution from `k` is therefore `k` times the entire remaining cost sum.
- The other contribution for the chosen segment is the prefix sum of `nums` at its end multiplied by that segment's cost sum.
- Every partition has a first segment. Trying all its endpoints and combining each with the optimal remaining suffix gives the minimum.

## Edge Cases

- A single-element array has exactly one possible partition.
- Prefix sums, products, and DP values use `long` to avoid overflow.

## Complexity

- Time: $O(n^2)$.
- Space: $O(n)$.

## Tags

- Array
- Dynamic Programming
- Prefix Sum
