# 2301. Match Substring After Replacement

## Idea

- Store each allowed replacement in a table indexed by its original and replacement characters.
- Try every starting position in `s` where `sub` fits.
- At each position, compare characters one by one; they match if they are equal or the direct replacement is allowed.

## Why It Works

- Each character of `sub` can be replaced independently at most once, so a matching position needs either no change or one explicitly listed replacement.
- Checking every possible starting position considers every substring of the required length.
- If every character matches at one position, those independent changes make `sub` equal to that substring; otherwise no tested position is possible.

## Edge Cases

- Replacements are directional: allowing `a` to become `b` does not allow `b` to become `a`.
- Mappings cannot be chained for one character, and an empty mapping list still permits exact matches.
- Uppercase letters, lowercase letters, and digits fit in the fixed ASCII table and remain distinct.

## Complexity

- Time: $O((n-m+1)m + r)$, where $n$ is the length of `s`, $m$ is the length of `sub`, and $r$ is the number of mappings.
- Space: $O(1)$ for the fixed-size ASCII table.

## Tags

- String
- String Matching
- Array
