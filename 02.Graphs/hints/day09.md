# Day 9 · Hints · BFS patterns

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Rotting Oranges · [`Q1_RottingOranges.java`](../solve/day09/Q1_RottingOranges.java)

<details><summary>Hint 1 · Nudge</summary>

All rotten oranges spread **at the same time**. Running a separate BFS from each would mix up the minutes. How can one BFS start from all of them?
</details>

<details><summary>Hint 2 · Approach</summary>

Put every rotten orange in the queue before the loop starts. Each BFS level = one minute. **G-3 · multi-source BFS**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Count fresh oranges first. Process level by level (`size = queue.size()`), minutes++ only if the level rotted something. At the end, fresh > 0 → `-1`. No oranges at all → `0`.
</details>

---

## Q2 · 01 Matrix · [`Q2_ZeroOneMatrix.java`](../solve/day09/Q2_ZeroOneMatrix.java)

<details><summary>Hint 1 · Nudge</summary>

BFS from every `1` to find its nearest `0` is `O((mn)²)`. Flip it: who should the BFS start from?
</details>

<details><summary>Hint 2 · Approach</summary>

Start from **all** zeros at once (distance 0); the BFS reaches each `1` first via its nearest zero. **G-3**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`dist = -1` for ones, `0` for zeros (enqueue those). Pop `(r, c)`; for an unvisited neighbour set `dist = dist[r][c] + 1` and enqueue.
</details>

---

## Q3 · Surrounded Regions · [`Q3_SurroundedRegions.java`](../solve/day09/Q3_SurroundedRegions.java)

<details><summary>Hint 1 · Nudge</summary>

Deciding "is this region surrounded?" is awkward. Which `O` cells are **definitely not** captured?
</details>

<details><summary>Hint 2 · Approach</summary>

Any `O` connected to the border is safe. DFS from every border `O`, marking safe cells. Everything else flips. **G-4 · think backwards from the border**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Mark safe cells with a temp char like `'S'`. Final pass: `'O' → 'X'`, `'S' → 'O'`.
</details>

---

## Q4 · Is Graph Bipartite? · [`Q4_IsGraphBipartite.java`](../solve/day09/Q4_IsGraphBipartite.java)

<details><summary>Hint 1 · Nudge</summary>

Try painting nodes with 2 colours so that every edge has different colours at its ends. Once you paint one node, are its neighbours' colours forced?
</details>

<details><summary>Hint 2 · Approach</summary>

Yes. BFS/DFS assigning the opposite colour; a neighbour already painted the **same** colour → not bipartite. **G-5 · 2-colouring**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`color[] = 0` (unpainted), `1`, `-1`. Start a BFS from **every** unpainted node (the graph can be disconnected).
</details>

---

## Q5 · Pacific Atlantic Water Flow · [`Q5_PacificAtlanticWaterFlow.java`](../solve/day09/Q5_PacificAtlanticWaterFlow.java)

<details><summary>Hint 1 · Nudge</summary>

Simulating water from each cell is slow. Like Surrounded Regions, can you start from the **oceans** instead?
</details>

<details><summary>Hint 2 · Approach</summary>

Reverse the flow: from each ocean's border cells, DFS **uphill** (to neighbours with height `>=` current). **G-4**, done twice.
</details>

<details><summary>Hint 3 · Almost there</summary>

Two boolean grids `pac`, `atl`. Pacific = top row + left column, Atlantic = bottom row + right column. Answer = cells true in both.
</details>
