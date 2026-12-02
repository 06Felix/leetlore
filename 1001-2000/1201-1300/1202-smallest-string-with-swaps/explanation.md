# 1202. Smallest String With Swaps

## Idea

- Use disjoint set union to group indices connected by the allowed swaps.
- Count the available letters in each group.
- Walk through the indices from left to right and place the smallest remaining letter from that index's group.

## Why It Works

- Repeated swaps along connected edges can rearrange the characters in a group in any order, but no character can move between different groups.
- At each index, choosing the smallest letter still available in its group makes that position as small as possible without affecting other groups.
- Processing indices from left to right therefore produces the lexicographically smallest reachable string.

## Edge Cases

- With no pairs, every index is its own group and the string is unchanged.
- Duplicate letters and repeated swap pairs are naturally handled by the counts and union operations.

## Complexity

- Time: $O((n + m)\alpha(n) + 26n)$, where $n$ is the string length and $m$ is the number of pairs.
- Space: $O(26n)$ for the letter counts and disjoint-set arrays.

## Tags

- String
- Union Find
- Counting
