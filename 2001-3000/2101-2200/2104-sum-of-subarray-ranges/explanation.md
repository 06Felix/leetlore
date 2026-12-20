# 2104. Sum of Subarray Ranges

## Idea

- Choose each index as the start of a subarray.
- Extend the end to the right while maintaining the smallest and largest values seen.
- Add their difference to the answer for each extension.

## Why It Works

- Each subarray has a unique start and end, so the two loops visit every subarray of length at least two exactly once.
- Updating the minimum and maximum as the end moves gives the range of the current subarray without rescanning it.
- Single-element subarrays have range zero, so skipping them does not change the answer.

## Edge Cases

- A single element or an array of equal values has total range zero.
- Cast before subtracting: even one range can exceed the `int` limit when values have opposite signs.

## Complexity

- Time: $O(n^2)$.
- Space: $O(1)$.

## Tags

- Array
- Enumeration
