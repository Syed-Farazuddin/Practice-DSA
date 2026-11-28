# Day 12 · Hints · Union-Find & MST

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Redundant Connection · [`Q1_RedundantConnection.java`](../solve/day12/Q1_RedundantConnection.java)

<details><summary>Hint 1 · Nudge</summary>

Add edges one at a time. At what moment does adding an edge create a cycle?
</details>

<details><summary>Hint 2 · Approach</summary>

When its two ends are **already connected**. Union-Find answers "same group?" in near-O(1). **G-12 · Union-Find**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`parent[i] = i`; `find` with path compression; `union` returns false if already same root → that edge is the answer. Nodes are 1-indexed (`parent` size `n + 1`).
</details>

---

## Q2 · Number of Operations to Make Network Connected · [`Q2_NumberOfOperationsToMakeNetworkConnected.java`](../solve/day12/Q2_NumberOfOperationsToMakeNetworkConnected.java)

<details><summary>Hint 1 · Nudge</summary>

How many cables does it take to connect `n` computers at minimum? And if you have `c` separate groups, how many moves joins them?
</details>

<details><summary>Hint 2 · Approach</summary>

Need `>= n - 1` cables, else `-1`. Otherwise answer = components - 1 (redundant cables can always be moved). **G-12** (or DFS) to count components.
</details>

<details><summary>Hint 3 · Almost there</summary>

`components = n`; every successful union → `components--`. Return `components - 1`.
</details>

---

## Q3 · Accounts Merge · [`Q3_AccountsMerge.java`](../solve/day12/Q3_AccountsMerge.java)

<details><summary>Hint 1 · Nudge</summary>

Two accounts are the same person if they share any email. That's "connected", transitively. What should the nodes be?
</details>

<details><summary>Hint 2 · Approach</summary>

Union each account's emails together (or union account indexes that share an email). Then group emails by root. **G-12**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Map `email → first account index`; when an email is seen again, `union(i, thatIndex)`. Then `root → TreeSet<email>`. Output `[name, ...sorted emails]`.
</details>

---

## Q4 · Min Cost to Connect All Points · [`Q4_MinCostToConnectAllPoints.java`](../solve/day12/Q4_MinCostToConnectAllPoints.java)

<details><summary>Hint 1 · Nudge</summary>

Connect everything, no cycles needed, minimum total length. What's that structure called?
</details>

<details><summary>Hint 2 · Approach</summary>

A minimum spanning tree. Every pair is an edge (Manhattan distance). **G-13 · MST** (Prim's is simplest on a dense graph).
</details>

<details><summary>Hint 3 · Almost there</summary>

Prim `O(n²)`: `minDist[]` to the tree, start at point 0. Repeat `n` times: pick the cheapest point not in the tree, add its cost, update `minDist` of the others. No heap needed.
</details>

---

## Q5 · Swim in Rising Water · [`Q5_SwimInRisingWater.java`](../solve/day12/Q5_SwimInRisingWater.java)

<details><summary>Hint 1 · Nudge</summary>

At time `t`, you can stand on any cell with height `<= t`. The answer is the smallest `t` for which a path exists. Have you seen "path whose cost is its maximum" before?
</details>

<details><summary>Hint 2 · Approach</summary>

Same as Path With Minimum Effort: a path's cost is its **max height**. Minimax Dijkstra (**G-9**), or Union-Find adding cells in height order until start and end connect (**G-12**).
</details>

<details><summary>Hint 3 · Almost there</summary>

Dijkstra: start cost `grid[0][0]`, `newCost = max(cost, grid[nr][nc])`, return when you pop `(n-1, n-1)`.
</details>
