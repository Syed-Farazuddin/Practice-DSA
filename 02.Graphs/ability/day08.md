# Day 8 · Ability · BFS & DFS basics

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Find if Path Exists | G-1 · build adjacency list + BFS/DFS | start |
| Q2 | Flood Fill | G-2 · grid DFS | 🔀 implicit graph: cells + 4 directions |
| Q3 | Number of Provinces | G-1 · count components | ➕ outer loop starting a DFS per unvisited node |
| Q4 | Number of Islands | G-1 + G-2 | ➕ Q3's counting on Q2's grid |
| Q5 | Max Area of Island | G-2 · DFS that returns a value | ➕ DFS returns size |

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** no edge list. The grid **is** the graph: a cell's neighbours are computed with direction arrays.
- **Learn:** [`study/01-graph-basics.md`](../study/01-graph-basics.md) · "Grids are graphs", then [`study/02-traversals-bfs-dfs.md`](../study/02-traversals-bfs-dfs.md) · "Grid DFS: flood fill".
- **Bridge drill:** write `for (int[] d : DIRS) { int nr = r + d[0], nc = c + d[1]; if (in bounds) ... }` from memory.
- **Retry with:** "DFS into neighbours that still have the old colour. Same colour → return early."

## Solved Q2 → unlock Q3

- **What's new:** **counting** components: an outer loop that starts a new traversal at each unvisited node.
- **Learn:** `study/02-traversals-bfs-dfs.md` · "Counting connected components".
- **Bridge drill:** draw 5 nodes with edges `0-1, 2-3`. Run the outer loop by hand: DFS starts at 0, 2, 4 → 3 components.
- **Retry with:** "Each time the outer loop finds an unvisited city, that's a new province."

## Solved Q3 → unlock Q4

- **What's new:** Q3's counting on Q2's grid. Plus "sink the land" to avoid a visited array.
- **Learn:** same file · "Grid DFS: flood fill" + "Counting connected components".
- **Bridge drill:** copy your Q2 DFS, change "old colour" to `'1'` and "new colour" to `'0'`.
- **Retry with:** "Every unvisited `'1'` starts an island; sink it all."

## Solved Q4 → unlock Q5

- **What's new:** the DFS **returns** something (its island's size) instead of `void`.
- **Learn:** same file · "DFS (Depth-First Search)", the returning-DFS variant.
- **Bridge drill:** change your Q4 DFS signature to `int dfs(...)` returning `1 + sum of 4 calls`, 0 for water.
- **Retry with:** "max over all starts of dfs(start)."
