# Day 10 · Ability · Cycles & topological sort

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Course Schedule | G-6 · Kahn's algorithm (cycle check) | 🔀 directed graphs, indegrees |
| Q2 | Course Schedule II | G-6 · topo order | ➕ record the pop order |
| Q3 | Find Eventual Safe States | G-6 on the reversed graph (or 3-colour DFS) | ➕ reverse edges, use outdegree |
| Q4 | Minimum Height Trees | G-7 · leaf peeling | ➕ Kahn's idea on an undirected tree |
| Q5 | Alien Dictionary | G-6 · build the graph yourself | ➕ edges come from word comparisons |

One idea (Kahn's algorithm) bent five ways. If Q1 works but later ones don't, the gap is **modelling**, not the algorithm.

---

## Solved Day 9 but stuck on Q1

- **What's new:** **directed** edges, and "can everything be ordered?" = "is there no cycle?".
- **Learn:** [`study/03-cycles-and-topological-sort.md`](../study/03-cycles-and-topological-sort.md) · "Cycle detection in a DIRECTED graph" + "Topological sort".
- **Bridge drill:** for edges `0→1, 1→2, 2→0` compute indegrees. Which node can Kahn start with? (None → cycle.)
- **Retry with:** "Take courses with zero prerequisites left; did I take all of them?"

## Solved Q1 → unlock Q2

- **What's new:** just output the order.
- **Learn:** same file · "Topological sort".
- **Bridge drill:** add `order[idx++] = u;` to your Q1 pop. Done.
- **Retry with:** "The pop order is the answer."

## Solved Q2 → unlock Q3

- **What's new:** the condition is about **outgoing** edges (all lead to safe nodes), so run Kahn on the **reversed** graph from terminal nodes.
- **Learn:** same file · "Cycle detection in a DIRECTED graph" (3-colour DFS) + "Topological sort".
- **Bridge drill:** for `0→1, 1→2, 2→1, 3→4`: which nodes are terminal? Which can only reach terminal nodes?
- **Retry with:** "Safe = I can be 'peeled' from the sinks backwards."

## Solved Q3 → unlock Q4

- **What's new:** undirected tree, degree instead of indegree, and peeling in **layers** until 1-2 nodes remain.
- **Learn:** same file · "Topological sort" (the BFS mechanics are identical).
- **Bridge drill:** draw a path `0-1-2-3-4`. Peel leaves: `{0,4}` → `{1,3}` → `{2}`. The middle remains.
- **Retry with:** "Remove all leaves at once, repeat while more than 2 nodes remain."

## Solved Q4 → unlock Q5

- **What's new:** nobody gives you edges. You **derive** them by comparing adjacent words, then it's Q2. Plus the prefix edge case.
- **Learn:** [`study/cheat-sheet.md`](../study/cheat-sheet.md) · "Spot the hidden graph".
- **Bridge drill:** from `["wrt","wrf","er","ett","rftt"]` list the 4 edges (`t→f, w→e, r→t, e→r`).
- **Retry with:** "First differing letter of each adjacent pair = one edge. Then topo sort."
