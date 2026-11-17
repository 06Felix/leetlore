# 2911. Minimum Changes to Make K Semi-palindromes

## Idea

- First calculate the cost of turning every substring into one semi-palindrome.
- For one substring, try every proper divisor `gap` of its length. Characters with the same position modulo `gap` form one group, and each group must be a palindrome.
- Then use partition DP: `dp[part][end]` is the fewest changes for the first `end` characters split into `part` valid pieces.

## Why It Works

- Once a divisor is fixed, each group is independent. Every mismatched mirrored character pair needs exactly one change, so counting mismatches gives the cost for that divisor.
- The best semi-palindrome cost for a substring is the minimum over all of its allowed divisors.
- Every partition has a final piece. Trying every legal start of that piece, together with the best partition before it, considers every possible split into `k` pieces.

## Edge Cases

- A semi-palindrome must have length at least two because a one-character string has no proper positive divisor.
- The DP therefore starts each piece after at least two characters.
- Strings that are already semi-palindromes contribute zero changes for their matching divisor.

## Complexity

- Time: $O(n^3 \log n + kn^2)$.
- Space: $O(n^2 + kn)$.

## Tags

- String
- Dynamic Programming
- Enumeration
