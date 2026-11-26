# 3360. Stone Removal Game

## Idea

- Simulate the game, starting with 10 stones required for Alice's first move.
- After each successful move, reduce the next required amount by one and switch turns.
- When the current player cannot remove enough stones, the other player wins.

## Why It Works

- Each turn has exactly one permitted move, so there are no choices to optimize.
- `alice` identifies the player whose turn is next. The loop stops when that player cannot move, so Alice wins exactly when it is Bob's turn.

## Edge Cases

- With fewer than 10 stones, Alice cannot make the first move and loses.
- If the pile contains exactly the required number of stones, that move succeeds and the other player loses on the next turn.

## Complexity

- Time: $O(1)$: at most nine moves are possible under the constraint $n \le 50$.
- Space: $O(1)$.

## Tags

- Math
- Simulation
- Game Theory
