# 2262. Total Appeal of A String

## Idea

- Track the total appeal of all substrings ending at the current position in `sum`.
- Store the previous occurrence of each letter as a one-based index, or zero if it has not appeared.
- Add the current ending-position total to the overall answer at each step.

## Why It Works

- Extending each previous substring preserves its distinct letters.
- The current letter adds one new distinct character exactly for starting positions after its previous occurrence; there are `i + 1 - last[idx]` such substrings, including the new one-character substring.
- Summing the ending-position totals counts every substring exactly once.

## Edge Cases

- Repeated letters add appeal only to substrings starting after their previous occurrence.
- The answer uses `long` because the total can exceed the `int` range.

## Complexity

- Time: $O(n)$.
- Space: $O(1)$ for 26 letters.

## Tags

- String
- Dynamic Programming
- Counting
