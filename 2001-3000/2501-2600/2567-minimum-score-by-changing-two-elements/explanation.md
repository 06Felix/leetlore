# 2567. Minimum Score by Changing Two Elements

## Idea

- Sort the array. The score is then its last value minus its first value.
- With two changes, the only useful choices are removing the two smallest values, the two largest values, or one value from each end.
- Calculate the score left by each of those three choices.

## Why It Works

- Changing an element can move it inside the final range, so it effectively removes one extreme value from consideration.
- Any element that is not among the three smallest or three largest values cannot improve the final range.
- The three cases cover every way to distribute two changes across the low and high ends.

## Edge Cases

- When the array has exactly three elements, one of the three choices leaves a single unchanged value, producing score zero.
- Duplicates work naturally after sorting.

## Complexity

- Time: $O(n \log n)$ for sorting.
- Space: $O(1)$ beyond the sorting implementation.

## Tags

- Array
- Sorting
- Greedy
