# Graphs Cheat Sheet

## Build the graph (30 seconds)

```java
List<List<Integer>> adj = new ArrayList<>();
for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }   // drop the 2nd add if directed
```

## Algorithms at a glance

| Algorithm | Data structure | Time | Remember |
|---|---|---|---|
| BFS | Queue + visited | O(V + E) | Mark visited on push. Shortest path when unweighted |
| DFS | Recursion / stack | O(V + E) | Post-order for topo sort |
| Multi-source BFS | Queue seeded with all sources | O(V + E) | Rotting Oranges, 01 Matrix |
| Bipartite | BFS colouring | O(V + E) | Loop over all components |
| Undirected cycle | DFS with parent / DSU | O(V + E) | |
| Directed cycle | DFS with 3 colours / Kahn | O(V + E) | Grey neighbour = cycle |
| Topological sort | Kahn: in-degrees + queue | O(V + E) | `count < V` → cycle |
| 0-1 BFS | Deque | O(V + E) | 0 → front, 1 → back |
| Dijkstra | Min-heap `{node, dist}` | O(E log V) | Skip stale entries. No negative weights |
| Bellman-Ford | Edge list, V-1 rounds | O(V·E) | k stops → k+1 rounds on a copy |
| Floyd-Warshall | Matrix | O(V³) | `k` loop outermost |
| DSU | parent[] + size[] | ~O(1) | Path compression + union by size |
| Kruskal | Sorted edges + DSU | O(E log E) | |
| Prim | Min-heap | O(E log V) | |
| Tarjan bridges | tin[], low[] | O(V + E) | `low[v] > tin[u]` → bridge |
| Kosaraju SCC | 2 DFS + reversed graph | O(V + E) | Finish order, reverse, pop |
| Hierholzer | DFS removing edges | O(E) | Add node after its edges |

## Spot the hidden graph

| Clue in the problem | Graph |
|---|---|
| Grid of cells | Cells are nodes, 4/8 neighbours |
| "Change one letter at a time" | Words are nodes |
| "Prerequisites", "must come before", "dependencies" | DAG → topological sort |
| "Connected", "groups", "merge if they share" | Components → DFS / DSU |
| "Minimum time/cost to reach" | Shortest path |
| "Cheapest way to connect all" | MST |
| "Minimum number of moves" | BFS over states |

## Edge cases to check

- Disconnected graph: loop over all vertices, not just vertex 0.
- 1-indexed nodes: allocate `n + 1`.
- Self-loops and duplicate edges.
- Unreachable target: return `-1`, not `Integer.MAX_VALUE`.
- `dist + weight` overflow: use `(int) 1e9` as infinity or `long`.
