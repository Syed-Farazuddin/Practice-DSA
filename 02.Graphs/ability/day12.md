# Day 12 · Ability · Union-Find & MST

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Redundant Connection | G-12 · Union-Find | 🔀 new data structure |
| Q2 | Operations to Make Network Connected | G-12 · count components | ➕ count successful unions |
| Q3 | Accounts Merge | G-12 · union by shared key, then group | ➕ nodes are strings / indexes |
| Q4 | Min Cost to Connect All Points | G-13 · MST (Prim or Kruskal) | 🔀 minimum total edge weight |
| Q5 | Swim in Rising Water | G-9 minimax Dijkstra (or G-12 by height) | 🔀 back to Day 11 |

---

## Solved Day 11 but stuck on Q1

- **What's new:** Union-Find (DSU): `find` with path compression and `union` by size/rank.
- **Learn:** [`study/05-union-find-and-mst.md`](../study/05-union-find-and-mst.md) · "Union-Find (DSU)".
- **Bridge drill:** write a `DSU` class from memory (≈15 lines). Test: union(1,2), union(2,3), find(1)==find(3).
- **Retry with:** "The first edge whose ends already share a root."

## Solved Q1 → unlock Q2

- **What's new:** using DSU to **count** components, plus a counting argument (`n - 1` cables needed).
- **Learn:** same file · "Union-Find (DSU)".
- **Bridge drill:** add a `components` field to your DSU that decrements on each successful union.
- **Retry with:** "Not enough cables → -1. Else components - 1."

## Solved Q2 → unlock Q3

- **What's new:** nodes aren't `0..n-1` ints out of the box. You must **choose** what to union (account indexes, linked through an `email → index` map) and then group the result.
- **Learn:** same file · "Union-Find (DSU)".
- **Bridge drill:** for 3 accounts where 0 and 2 share an email, write the `email → index` map and the one union it triggers.
- **Retry with:** "Union accounts that share an email; group emails by root; sort."

## Solved Q3 → unlock Q4 🔀

- **What's new:** not "are they connected?" but "connect everything **as cheaply as possible**": MST.
- **Learn:** same file · "Minimum Spanning Tree (MST)". Kruskal = sort edges + your DSU. Prim = Dijkstra-like.
- **Bridge drill:** Kruskal on 4 nodes by hand: sort edges, take each one that joins two different components.
- **Retry with:** "Complete graph → Prim's `O(n²)` without a heap."

## Solved Q4 → unlock Q5 🔀

- **What's new:** it's Day 11 Q3 in disguise: path cost = max height on it.
- **Learn:** [`study/04-shortest-paths.md`](../study/04-shortest-paths.md) · "Dijkstra" (minimax variant).
- **Bridge drill:** reread your Path With Minimum Effort. List the 2 lines that change.
- **Retry with:** "Dijkstra where cost = max(cost so far, height of the next cell)."
