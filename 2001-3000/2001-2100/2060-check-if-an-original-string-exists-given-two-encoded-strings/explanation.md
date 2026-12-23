# 2060. Check if an Original String Exists Given Two Encoded Strings

## Idea

- Search states `(i, j, diff)`, where `i` and `j` are positions in the encodings and `diff` is the unmatched length from the first encoding minus that from the second.
- Try each possible numeric prefix, because adjacent digits may represent one number or several lengths.
- Memoize visited states so the same remaining problem is not explored twice.

## Why It Works

- A positive difference leaves wildcard characters from the first encoding to match against the second; a negative difference is the reverse.
- When the difference is zero, explicit letters must match. Otherwise, an explicit letter on the shorter side can consume one wildcard.
- The search tries each allowed digit split and succeeds only when both encodings finish with no unmatched characters.

## Edge Cases

- Consecutive digits can have multiple interpretations, such as `12` or `1` followed by `2`.
- Reinitialize the visited set on every public call so repeated calls are independent.

## Complexity

- Time: $O(S)$, where $S$ is the number of reachable `(i, j, diff)` states; each state tries at most three digits from each side.
- Space: $O(S + n + m)$ for visited states and the recursion stack.

## Tags

- String
- Dynamic Programming
- Memoization
