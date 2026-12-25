# 672. Bulb Switcher II

## Idea

- Pressing a button twice cancels its effect, so only whether each button is pressed an odd or even number of times matters.
- The first three bulbs distinguish all possible resulting patterns when `n >= 3`; fewer bulbs can distinguish fewer patterns.
- Return the number of patterns for the relevant bulb and press counts.

## Why It Works

- The flip pattern repeats every six bulbs, and the first three bulb states determine the effects of the button choices on the rest.
- With no presses only the initial state is possible. For three or more bulbs, one press gives four states, two presses give seven, and three or more give eight.
- Pressing the same button twice adds two operations without changing the state. A single all-bulbs press has the same effect as pressing both the even and odd buttons, allowing an extra operation without changing a state. Together these observations account for the required exact press count.

## Edge Cases

- One bulb has two possible states after at least one press.
- Two bulbs have three states after one press and four after at least two.

## Complexity

- Time: $O(1)$.
- Space: $O(1)$.

## Tags

- Math
- Bit Manipulation
