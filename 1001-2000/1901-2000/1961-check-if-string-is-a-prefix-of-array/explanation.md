# 1961. Check If String Is a Prefix of Array

## Idea

- Walk through the words in order, comparing their characters with `s` using a single position pointer.
- Stop on the first mismatch, or when a word would extend past the end of `s`.
- Return true only when all of `s` has been matched at the end of a word.

## Why It Works

- The pointer represents exactly how many characters of the word prefix have matched `s`.
- A mismatch cannot be fixed by adding later words because concatenation does not change earlier characters.
- Checking for completion after a whole word ensures the match uses a prefix of complete words, not part of a word.

## Edge Cases

- If `s` ends in the middle of a word, the answer is false.
- If all words are exhausted before `s` is matched, the answer is false.
- Extra words after a complete match do not matter.

## Complexity

- Time: $O(|s|)$ under the nonempty-word constraints.
- Space: $O(1)$.

## Tags

- Array
- String
- Two Pointers
