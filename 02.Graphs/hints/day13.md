# Day 13 · Hints · Hard graphs

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Word Ladder · [`Q1_WordLadder.java`](../solve/day13/Q1_WordLadder.java)

<details><summary>Hint 1 · Nudge</summary>

Nobody gave you a graph, but there is one. What are the nodes, and when are two of them connected?
</details>

<details><summary>Hint 2 · Approach</summary>

Words are nodes; an edge = one letter different. Shortest transformation = BFS. **G-14 · BFS on an implicit graph**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Don't compare all pairs. For each word, try all 26 letters at each position and check a `HashSet`. Remove a word from the set when you enqueue it. Answer counts words, so start at 1.
</details>

---

## Q2 · Strongly Connected Components (Kosaraju) · [`Q2_StronglyConnectedComponents.java`](../solve/day13/Q2_StronglyConnectedComponents.java)

<details><summary>Hint 1 · Nudge</summary>

A DFS from an arbitrary node can leak into other components. If you started from a node in a "sink" component, would it leak?
</details>

<details><summary>Hint 2 · Approach</summary>

No. Kosaraju finds sink-first order: DFS to get finish order, reverse all edges, then DFS in reverse finish order; each DFS tree is one SCC. **G-15 · Kosaraju**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Pass 1: push a node to a stack **after** visiting its children. Build the transpose graph. Pass 2: pop nodes; for each unvisited one, DFS in the transpose and count++.
</details>

---

## Q3 · Critical Connections in a Network · [`Q3_CriticalConnectionsInANetwork.java`](../solve/day13/Q3_CriticalConnectionsInANetwork.java)

<details><summary>Hint 1 · Nudge</summary>

Removing edge `(u, v)` disconnects the graph if `v`'s side has no other way to get back up to `u` or above. How could a DFS measure "how high can this subtree reach"?
</details>

<details><summary>Hint 2 · Approach</summary>

Discovery time `tin[]` and `low[]` = earliest `tin` reachable from the subtree using one back edge. **G-16 · Tarjan's bridges**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`dfs(u, parent)`: `tin = low = timer++`. For child `v` unvisited: recurse, `low[u] = min(low[u], low[v])`, and if `low[v] > tin[u]` → bridge. Visited and not parent: `low[u] = min(low[u], tin[v])`.
</details>

---

## Q4 · Reconstruct Itinerary · [`Q4_ReconstructItinerary.java`](../solve/day13/Q4_ReconstructItinerary.java)

<details><summary>Hint 1 · Nudge</summary>

You must use every ticket exactly once. That's "visit every **edge** once", not every node. Greedy lexical order can dead-end; what fixes that without backtracking?
</details>

<details><summary>Hint 2 · Approach</summary>

Eulerian path with Hierholzer's algorithm: DFS always taking the smallest destination, and append a node only **after** all its edges are used. Reverse at the end. **G-17 · Euler path**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`Map<String, PriorityQueue<String>>`. `dfs(a)`: while `a` has tickets, `dfs(pq.poll())`; then `route.addFirst(a)`. Start at `"JFK"`.
</details>
