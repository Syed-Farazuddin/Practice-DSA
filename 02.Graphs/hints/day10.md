# Day 10 · Hints · Cycles & topological sort

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Course Schedule · [`Q1_CourseSchedule.java`](../solve/day10/Q1_CourseSchedule.java)

<details><summary>Hint 1 · Nudge</summary>

When is it impossible to finish all courses? Think about two courses that each require the other.
</details>

<details><summary>Hint 2 · Approach</summary>

Impossible exactly when the directed graph has a **cycle**. Kahn's algorithm: repeatedly take courses with no remaining prerequisites. **G-6 · topological sort**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Edge `pre → course`. `indegree[]`; queue all with indegree 0; pop, count++, decrement neighbours, enqueue new zeros. Answer: `count == numCourses`.
</details>

---

## Q2 · Course Schedule II · [`Q2_CourseScheduleII.java`](../solve/day10/Q2_CourseScheduleII.java)

<details><summary>Hint 1 · Nudge</summary>

Your Q1 already pops courses in a valid order. What if you wrote it down?
</details>

<details><summary>Hint 2 · Approach</summary>

The pop order of Kahn's algorithm **is** a topological order. **G-6**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Fill `order[idx++]` on each pop. If `idx < numCourses` there was a cycle → return `new int[0]`.
</details>

---

## Q3 · Find Eventual Safe States · [`Q3_FindEventualSafeStates.java`](../solve/day10/Q3_FindEventualSafeStates.java)

<details><summary>Hint 1 · Nudge</summary>

A node is unsafe if some path from it can loop forever. Terminal nodes are safe. Which nodes are safe because **all** their edges lead to safe nodes?
</details>

<details><summary>Hint 2 · Approach</summary>

Reverse every edge and run Kahn starting from the terminal nodes (outdegree 0): everything that gets popped is safe. Or DFS with 3 colours (white / on-stack / done-safe). **G-6**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Kahn version: `outdeg[u]` in the original graph; reverse adjacency `rev[v].add(u)`. Pop `v`, for each `u` in `rev[v]` decrement `outdeg[u]`; at 0 it's safe. Return safe nodes **sorted**.
</details>

---

## Q4 · Minimum Height Trees · [`Q4_MinimumHeightTrees.java`](../solve/day10/Q4_MinimumHeightTrees.java)

<details><summary>Hint 1 · Nudge</summary>

BFS from every node is `O(n²)`. Where are the roots of a minimum-height tree, intuitively: near the leaves or near the "middle"?
</details>

<details><summary>Hint 2 · Approach</summary>

The middle of the longest path. Find it by peeling leaves (degree 1) layer by layer, like Kahn's algorithm on an undirected tree. **G-7 · leaf peeling**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`n == 1` → `[0]`. Queue all degree-1 nodes; while `remaining > 2`: pop the whole layer, `remaining -= layer`, decrement neighbours, new degree-1 nodes form the next layer. Answer = what's left (1 or 2 nodes).
</details>

---

## Q5 · Alien Dictionary · [`Q5_AlienDictionary.java`](../solve/day10/Q5_AlienDictionary.java)

<details><summary>Hint 1 · Nudge</summary>

In a normal dictionary, what does comparing `"apple"` and `"apricot"` tell you about the alphabet? Only one fact. Which?
</details>

<details><summary>Hint 2 · Approach</summary>

Compare each **adjacent** pair of words; their first differing letters give one edge `a → b`. Then topological sort the letters. **G-6** on an implicit graph.
</details>

<details><summary>Hint 3 · Almost there</summary>

Add every letter that appears as a node (even with no edges). Invalid case: word 1 is longer and word 2 is its prefix (`"abc"` before `"ab"`) → return `""`. Cycle → `""`.
</details>
