# Day 9 · Ability · BFS patterns

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Rotting Oranges | G-3 · multi-source BFS, level by level | 🔀 from Day 8: BFS levels = time |
| Q2 | 01 Matrix | G-3 · multi-source BFS, distances | ➕ start from the "targets" instead |
| Q3 | Surrounded Regions | G-4 · DFS from the border | 🔀 think backwards |
| Q4 | Is Graph Bipartite? | G-5 · 2-colouring | 🔀 colour as you traverse |
| Q5 | Pacific Atlantic | G-4 · reverse flow from both borders | ➕ (of Q3) twice, uphill |

Three different ideas today. Solving Q1-Q2 doesn't unlock Q3: Q3 is a new trick.

---

## Solved Day 8 but stuck on Q1

- **What's new:** BFS **by levels** (each level = 1 minute) and starting from **many** sources at once.
- **Learn:** [`study/02-traversals-bfs-dfs.md`](../study/02-traversals-bfs-dfs.md) · "BFS (Breadth-First Search)" (level loop) and "BFS vs DFS: which one?".
- **Bridge drill:** write the level loop: `while (!q.isEmpty()) { int size = q.size(); for (i < size) {...} level++; }`.
- **Retry with:** "All rotten ones go in the queue at minute 0."

## Solved Q1 → unlock Q2

- **What's new:** choosing **which side** to start from. BFS from each `1` is too slow; BFS from all `0`s answers every cell at once.
- **Learn:** same file · "BFS (Breadth-First Search)".
- **Bridge drill:** in one sentence: "The distance from a 1 to the nearest 0 equals the distance from ___ to that 1."
- **Retry with:** "Zeros are rotten oranges; distance = minute it rots."

## Solved Q2 → unlock Q3 🔀

- **What's new:** inverting the question: instead of finding captured regions, find **safe** ones (touching the border).
- **Learn:** same file · "\"Think backwards\" trick".
- **Bridge drill:** on a 4×4 board, circle every `O` reachable from the border. Everything else is captured.
- **Retry with:** "DFS from each border `O`, mark safe, flip the rest."

## Solved Q3 → unlock Q4 🔀

- **What's new:** assigning a **label** (colour) during traversal and checking each edge for a conflict. Also: the graph may be disconnected.
- **Learn:** same file · "Bipartite check (2-colouring)".
- **Bridge drill:** try to 2-colour a triangle by hand. Where does it fail? (Odd cycles are never bipartite.)
- **Retry with:** "Neighbour uncoloured → opposite colour. Same colour → false."

## Solved Q4 → unlock Q5

- **What's new:** Q3's "start from the border" applied **twice** (one per ocean), and moving **uphill** because the flow is reversed.
- **Learn:** same file · "\"Think backwards\" trick".
- **Bridge drill:** write the condition for a reverse step: from `(r, c)` you may go to a neighbour if `h[n] >= h[r][c]`.
- **Retry with:** "Reachable-from-Pacific ∩ reachable-from-Atlantic."
