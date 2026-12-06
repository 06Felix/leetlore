# 3561. Resulting String After Adjacent Removals

## Idea

- Process the string from left to right, keeping the remaining characters in a stack.
- If the next character and the stack's top are consecutive letters, remove the top instead of adding the new character.
- Letters differ by 1 for ordinary consecutive pairs, or by 25 for the circular pair `a` and `z`.

## Why It Works

- After processing a prefix, the stack is the result of repeatedly removing its leftmost eligible pair.
- The stack has no removable pair inside it. Adding one character can create a new pair only at its end, so removing that pair matches the leftmost rule for the enlarged prefix.
- Removing the pair can expose another pair only when a later character arrives; the stack keeps the remaining prefix ready for that comparison.

## Edge Cases

- A pair can cancel in either alphabetic order, including both `az` and `za`.
- Removals can cascade as characters that were separated become adjacent; the stack handles this naturally.
- If every character is removed, the result is the empty string.

## Complexity

- Time: $O(n)$.
- Space: $O(n)$ for the stack.

## Tags

- String
- Stack
- Simulation
