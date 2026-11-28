# Good to practice · Hints · Graphs

Open one hint at a time. 10 more minutes after each.

---

## 1 · Clone Graph · [`CloneGraph.java`](../good_to_practice/CloneGraph.java)

<details><summary>Hint 1 · Nudge</summary>

When you copy a node's neighbour list, some neighbours have already been copied. How do you find their copies?
</details>

<details><summary>Hint 2 · Approach</summary>

`HashMap<Node, Node>` original → copy; it doubles as the visited set. **G-1 · traversal**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`clone(n)`: if in map return it; create copy, **put in map first**, then add `clone(neighbour)` for each neighbour.
</details>

---

## 2 · Making A Large Island · [`MakingALargeIsland.java`](../good_to_practice/MakingALargeIsland.java)

<details><summary>Hint 1 · Nudge</summary>

Flipping a `0` joins the islands around it. Recomputing island sizes after every flip is too slow. What could you precompute?
</details>

<details><summary>Hint 2 · Approach</summary>

Label each island with an id (2, 3, ...) and store its size. For each `0`: `1 + sum of sizes of distinct neighbouring ids`. **G-2 · island labelling**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Use a small `Set<Integer>` per zero (an island can touch it from 2 sides). If there are no zeros, answer = `n * n`.
</details>

---

## 3 · Bus Routes · [`BusRoutes.java`](../good_to_practice/BusRoutes.java)

<details><summary>Hint 1 · Nudge</summary>

You're counting **buses taken**, not stops. So what should a BFS node be?
</details>

<details><summary>Hint 2 · Approach</summary>

BFS over buses (or stops, but expanding a whole bus at a time). Map `stop → buses`. **G-14 · implicit-graph BFS**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`source == target` → 0. Start with all buses through `source` (level 1). Mark buses **and** stops visited, or it's too slow.
</details>

---

## 4 · Minimum Cost to Make at Least One Valid Path · [`MinimumCostToMakeValidPath.java`](../good_to_practice/MinimumCostToMakeValidPath.java)

<details><summary>Hint 1 · Nudge</summary>

Moving where the arrow points is free, any other way costs 1. A graph with only 0 and 1 weights: Dijkstra works, but is there something cheaper?
</details>

<details><summary>Hint 2 · Approach</summary>

**G-18 · 0-1 BFS** with a `Deque`: cost-0 edges go to the front, cost-1 edges to the back.
</details>

<details><summary>Hint 3 · Almost there</summary>

Arrow values 1..4 = right, left, down, up. Keep `dist[][]`; only push when you improve it.
</details>

---

## 5 · Parallel Courses III · [`ParallelCoursesIII.java`](../good_to_practice/ParallelCoursesIII.java)

<details><summary>Hint 1 · Nudge</summary>

A course can start when its **slowest** prerequisite finishes. In what order do you need to process courses so that's known?
</details>

<details><summary>Hint 2 · Approach</summary>

Topological order; finish time = own time + max finish of prerequisites. **G-20 · longest path in a DAG**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Kahn: `start[v] = max(start[v], finish[u])` when popping `u`. `finish[v] = start[v] + time[v-1]`. Answer = max finish.
</details>

---

## 6 · Shortest Path Visiting All Nodes · [`ShortestPathVisitingAllNodes.java`](../good_to_practice/ShortestPathVisitingAllNodes.java)

<details><summary>Hint 1 · Nudge</summary>

Standing on node 3 having seen `{0,1}` is a different situation from node 3 having seen `{0,1,2}`. So what's a "position" in this BFS?
</details>

<details><summary>Hint 2 · Approach</summary>

State = `(node, visitedMask)`. BFS over states starting from every node. **G-19 · BFS over states**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`seen[node][mask]`. Start: `(i, 1<<i)` for all `i`. Done when `mask == (1<<n) - 1`. Nodes may be revisited.
</details>

---

## 7 · Word Ladder II · [`WordLadderII.java`](../good_to_practice/WordLadderII.java)

<details><summary>Hint 1 · Nudge</summary>

Word Ladder finds the length. To list all shortest paths, what does the BFS need to remember for each word?
</details>

<details><summary>Hint 2 · Approach</summary>

BFS level by level recording each word's parents (all words one level up that lead to it). Then DFS back from `endWord`. **G-14 + backtracking**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Remove a whole level's words from the dictionary **after** finishing that level (not on first sight), so multiple parents are kept. Build paths backwards, reverse at the end.
</details>
