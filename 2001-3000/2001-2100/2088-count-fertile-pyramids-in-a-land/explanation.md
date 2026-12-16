# 2088. Count Fertile Pyramids in a Land

## Idea

- Let `dp[i][j]` be the maximum fertile pyramid height with that cell as its apex.
- Scan bottom to top for pyramids and top to bottom for inverse pyramids.
- An apex with maximum height `h` contributes `h - 1` pyramids, since height one is excluded.

## Why It Works

- A fertile apex can extend a pyramid only as far as all three supporting cells in the next row allow.
- Taking the minimum of their heights ensures every cell in the wider rows is fertile.
- Every height from two through the maximum is valid and counted once at its apex.

## Edge Cases

- Barren cells have height zero and cannot support a pyramid.
- Boundary cells have height at most one in their orientation and contribute nothing.

## Complexity

- Time: $O(mn)$.
- Space: $O(mn)$.

## Tags

- Array
- Dynamic Programming
- Matrix
