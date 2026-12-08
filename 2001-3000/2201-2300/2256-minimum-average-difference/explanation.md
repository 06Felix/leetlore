# 2256. Minimum Average Difference

## Idea

- Calculate the sum of the entire array first.
- Walk from left to right, keeping a running sum for the prefix ending at the current index.
- The remaining sum is `total - sum`, so both averages can be calculated without scanning either side again.

## Why It Works

- At index `i`, the running sum contains exactly the first `i + 1` elements; subtracting it from the total gives the sum of all remaining elements.
- Integer division computes the required rounded-down averages because every value is non-negative.
- Update the answer only for a strictly smaller difference. This keeps the earliest index when differences tie.

## Edge Cases

- At the last index, there are no remaining elements, so the right average is zero.
- A single-element array returns index zero.
- Sums use `long` because the total can exceed the `int` range.

## Complexity

- Time: $O(n)$.
- Space: $O(1)$.

## Tags

- Array
- Prefix Sum
