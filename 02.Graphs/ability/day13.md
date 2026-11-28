# Day 13 · Ability · Hard graphs

## Approach map

| Q | Problem | Approach | vs previous |
|---|---|---|---|
| Q1 | Word Ladder | G-14 · BFS on an implicit graph | 🔀 you generate neighbours |
| Q2 | Strongly Connected Components | G-15 · Kosaraju | 🔀 two DFS passes + reversed graph |
| Q3 | Critical Connections | G-16 · Tarjan bridges (tin / low) | 🔀 DFS timestamps |
| Q4 | Reconstruct Itinerary | G-17 · Hierholzer (Euler path) | 🔀 every edge once |

Every question today is a **named algorithm**. You can't derive them under pressure; learn each one, then code it.

---

## Solved Day 12 but stuck on Q1

- **What's new:** the graph is never built. Neighbours are generated on the fly (26 letters × each position).
- **Learn:** [`study/cheat-sheet.md`](../study/cheat-sheet.md) · "Spot the hidden graph", and [`study/06-advanced-graphs.md`](../study/06-advanced-graphs.md) · "BFS over states".
- **Bridge drill:** write `List<String> neighbours(String w, Set<String> dict)` alone and test it on `"hot"`.
- **Retry with:** "Plain BFS from `beginWord`; neighbours = one letter changed and in the dictionary."

## Solved Q1 → unlock Q2 🔀

- **What's new:** SCCs in a **directed** graph, Kosaraju's 3 steps.
- **Learn:** `study/06-advanced-graphs.md` · "Strongly Connected Components (SCC)".
- **Bridge drill:** on `0→1→2→0, 2→3`, write the finish-order stack, then the reversed edges, then run pass 2 by hand → 2 SCCs.
- **Retry with:** "Finish order → transpose → DFS in stack order, count trees."

## Solved Q2 → unlock Q3 🔀

- **What's new:** `tin[]` and `low[]` timestamps during DFS.
- **Learn:** `study/06-advanced-graphs.md` · "Bridges and articulation points (Tarjan)".
- **Bridge drill:** on a square `0-1-2-3-0` with an extra edge `3-4`, compute `tin` and `low` by hand. Only `3-4` has `low[v] > tin[u]`.
- **Retry with:** "Bridge when the child's subtree can't reach `u` or above without this edge."

## Solved Q3 → unlock Q4 🔀

- **What's new:** Euler path: use every **edge** once. Greedy-smallest with **post-order** insertion avoids dead ends.
- **Learn:** `study/06-advanced-graphs.md` · "Euler path and circuit".
- **Bridge drill:** tickets `JFK→KUL, JFK→NRT, NRT→JFK`. Greedy picks KUL first and gets stuck. Trace Hierholzer: route = `JFK NRT JFK KUL`.
- **Retry with:** "DFS smallest-first, add the airport after its tickets run out, reverse."
