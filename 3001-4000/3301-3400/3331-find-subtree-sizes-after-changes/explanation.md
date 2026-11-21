# 3331. Find Subtree Sizes After Changes

## Idea

- Traverse the original tree from the root while tracking the closest ancestor seen for each letter.
- When visiting a node, that tracked ancestor is exactly the node it should move under. Save this new parent without changing the original traversal tree.
- Record the traversal order, then process it backward to add every node's size into its new parent.

## Why It Works

- The per-letter tracker contains only nodes on the current root-to-node path, so it never selects a node outside the node's ancestry.
- Replacing a tracker entry when entering a node makes it point to the closest matching ancestor for every descendant.
- A new parent is always an original ancestor, so it appears earlier in preorder. Processing preorder in reverse therefore adds each completed subtree before its parent is handled.

## Edge Cases

- A node without a matching ancestor keeps its original parent.
- The root has no parent and remains the final accumulation point.
- The traversal is iterative, avoiding stack overflow for a tree with $10^5$ nodes.

## Complexity

- Time: $O(n)$.
- Space: $O(n)$.

## Tags

- Tree
- Depth-First Search
- Hash Table
