# 2243. Calculate Digit Sum of a String

## Idea

- While the string is longer than `k`, build its next version one group at a time.
- Sum the digits in each consecutive group of at most `k` characters, then append that sum to a `StringBuilder`.
- Repeat with the newly built string.

## Why It Works

- One iteration performs exactly one round from the statement: split into consecutive groups, replace each group with its digit sum, then join the replacements.
- Repeating only while the length exceeds `k` matches the required stopping condition.

## Edge Cases

- The final group may be shorter than `k`; the inner loop naturally stops at the end of the string.
- A group sum can have more than one digit, and `StringBuilder.append(int)` writes its full decimal representation.
- If the original length is already at most `k`, no round is performed.

## Complexity

- Time: $O(n)$ across all rounds for the given constraints.
- Space: $O(n)$ for the next string.

## Tags

- String
- Simulation
