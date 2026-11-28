# Day 11 · Ability · Shortest paths

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Shortest Path in Binary Matrix | G-8 · plain BFS | start (unweighted) |
| Q2 | Network Delay Time | G-9 · Dijkstra | 🔀 weighted edges |
| Q3 | Path With Minimum Effort | G-9 · minimax Dijkstra | ➕ path cost = max, not sum |
| Q4 | Cheapest Flights Within K Stops | G-10 · Bellman-Ford, k+1 rounds | 🔀 limit on edges breaks Dijkstra |
| Q5 | City With Smallest Neighbors | G-11 · Floyd-Warshall | 🔀 all pairs |

Four algorithms in one day. Each 🔀 is a separate tool; know **when** each applies (the study file's "Choosing" table).

---

## Solved Q1 → unlock Q2 🔀

- **What's new:** edges have weights, so BFS order ≠ distance order. Dijkstra = BFS with a priority queue.
- **Learn:** [`study/04-shortest-paths.md`](../study/04-shortest-paths.md) · "Dijkstra".
- **Bridge drill:** write Dijkstra from memory with the stale-entry check `if (d > dist[u]) continue;`.
- **Retry with:** "Shortest distance to every node from `k`; answer is the max."

## Solved Q2 → unlock Q3

- **What's new:** the path's cost is the **max** edge on it. Dijkstra still works because extending a path never lowers that max.
- **Learn:** same file · "Dijkstra" (+ the "Choosing" table).
- **Bridge drill:** change exactly one line in your Q2: `nd = d + w` → `nd = Math.max(d, w)`.
- **Retry with:** "Grid Dijkstra, cost = biggest step so far."

## Solved Q3 → unlock Q4 🔀

- **What's new:** a constraint on the **number of edges**. Dijkstra keeps only the cheapest way into each node, which might use too many stops. Bellman-Ford rounds = edges used.
- **Learn:** same file · "Bellman-Ford".
- **Bridge drill:** on `0→1 (100), 1→2 (100), 0→2 (500)`, `k = 0`: run one round with and without copying `dist`. Without the copy you wrongly get 200.
- **Retry with:** "`k+1` rounds of relaxing every edge from last round's copy."

## Solved Q4 → unlock Q5 🔀

- **What's new:** distances between **all pairs**, small `n`.
- **Learn:** same file · "Floyd-Warshall" + "Choosing".
- **Bridge drill:** write the triple loop from memory, `k` outermost, and say why `k` must be outermost (it's "using only nodes 0..k as stops").
- **Retry with:** "All-pairs distances, then count per city."
