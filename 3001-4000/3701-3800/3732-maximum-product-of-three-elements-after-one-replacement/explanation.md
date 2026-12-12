# 3732. Maximum Product of Three Elements After One Replacement

## Idea

- Keep the two original elements with the largest absolute values.
- Replace a third element with either `100000` or `-100000`, choosing the sign that makes their product non-negative.
- Track the two largest absolute values in one pass.

## Why It Works

- The replacement has the largest allowed magnitude, and its sign can make any pair's product non-negative.
- The best pair is therefore the one with the largest absolute product: the two largest absolute values.
- There is always a separate index to replace because the array has at least three elements. A product using only unchanged elements cannot exceed this result, since each original value also has magnitude at most `100000`.

## Edge Cases

- Two equal largest magnitudes are kept as two separate elements.
- If fewer than two elements are nonzero, the answer is zero.
- Use `long` for the product; it can exceed the `int` range.

## Complexity

- Time: $O(n)$.
- Space: $O(1)$.

## Tags

- Array
- Greedy
- Math
