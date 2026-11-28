# Day 8 · Hints · BFS & DFS basics

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Find if Path Exists in Graph · [`Q1_FindIfPathExistsInGraph.java`](../solve/day08/Q1_FindIfPathExistsInGraph.java)

<details><summary>Hint 1 · Nudge</summary>

You're given an edge list. Before you can walk anywhere, what structure do you need to answer "who are my neighbours?" quickly?
</details>

<details><summary>Hint 2 · Approach</summary>

Build an adjacency list (`List<List<Integer>>`), then BFS or DFS from `source` with a `visited` array. **G-1 · BFS / DFS traversal**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Undirected: add each edge **both** ways. Mark visited when you **push** (not when you pop) to avoid duplicates. Return true the moment you reach `destination`.
</details>

---

## Q2 · Flood Fill · [`Q2_FloodFill.java`](../solve/day08/Q2_FloodFill.java)

<details><summary>Hint 1 · Nudge</summary>

A grid is a graph. Who are a cell's neighbours, and which of them should change colour?
</details>

<details><summary>Hint 2 · Approach</summary>

DFS from the start cell to its 4 neighbours that have the **original** colour, repainting as you go. **G-2 · grid DFS (flood fill)**.
</details>

<details><summary>Hint 3 · Almost there</summary>

If `newColor == original`, return the image immediately, otherwise the "visited check" (colour still original) never stops the DFS. Use `int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}}`.
</details>

---

## Q3 · Number of Provinces · [`Q3_NumberOfProvinces.java`](../solve/day08/Q3_NumberOfProvinces.java)

<details><summary>Hint 1 · Nudge</summary>

If you start a DFS from one city, which cities does it reach? What does a city that's still unvisited afterwards tell you?
</details>

<details><summary>Hint 2 · Approach</summary>

Each DFS covers exactly one province. Count how many DFS calls you start from the outer loop. **G-1 · counting components**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Input is an adjacency **matrix**: neighbours of `i` are all `j` with `isConnected[i][j] == 1`. No need to build a list.
</details>

---

## Q4 · Number of Islands · [`Q4_NumberOfIslands.java`](../solve/day08/Q4_NumberOfIslands.java)

<details><summary>Hint 1 · Nudge</summary>

It's Number of Provinces, but the nodes are land cells. What's the outer loop now?
</details>

<details><summary>Hint 2 · Approach</summary>

Loop over every cell; on an unvisited `'1'`, count +1 and DFS to visit the whole island. **G-1 + G-2**.
</details>

<details><summary>Hint 3 · Almost there</summary>

"Sink" visited land by setting it to `'0'`: no separate visited array needed. Cells are `char`, compare with `'1'`.
</details>

---

## Q5 · Max Area of Island · [`Q5_MaxAreaOfIsland.java`](../solve/day08/Q5_MaxAreaOfIsland.java)

<details><summary>Hint 1 · Nudge</summary>

Your Q4 DFS already visits every cell of an island exactly once. What if it reported back how many?
</details>

<details><summary>Hint 2 · Approach</summary>

Make the DFS **return** the size: `1 + dfs(up) + dfs(down) + dfs(left) + dfs(right)`. **G-2**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Out of bounds or water → return 0. Sink before recursing. Answer = max over all starts (0 if no land).
</details>
