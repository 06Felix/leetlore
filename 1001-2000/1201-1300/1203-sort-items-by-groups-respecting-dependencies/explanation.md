# 1203. Sort Items by Groups Respecting Dependencies

## Idea

- Give each ungrouped item its own group, so every item can be handled uniformly.
- Build two dependency graphs: one for items and one for groups. A dependency across groups adds an edge to both graphs.
- Topologically sort both graphs. Place items into their groups in item order, then output the groups in group order.

## Why It Works

- Item order preserves dependencies within each group. Group order preserves dependencies between different groups.
- Outputting each group's items together ensures they remain contiguous.
- If either graph contains a cycle, no valid ordering can satisfy all dependencies and the function returns an empty array.

## Edge Cases

- Empty groups contribute no items to the answer.
- Multiple item dependencies can create repeated edges between groups; each edge increments and later decrements the group indegree.
- A cycle can exist only between groups even if the item graph itself is acyclic, so both sorts are necessary.

## Complexity

- Time: $O(n + m + e)$, where $e$ is the number of item dependencies.
- Space: $O(n + m + e)$ for the graphs, orders, and queues.

## Tags

- Graph
- Topological Sort
- Breadth-First Search
