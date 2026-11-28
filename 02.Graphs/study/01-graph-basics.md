# Graph Basics: Definitions, Types and Representations

A **graph** `G = (V, E)` is a set of **vertices** (nodes) `V` and **edges** `E` connecting pairs of vertices.
`V` = number of vertices, `E` = number of edges.

## Vocabulary

| Term | Meaning |
|---|---|
| **Adjacent / neighbour** | `u` and `v` are adjacent if an edge connects them |
| **Degree** | Number of edges touching a node. In a directed graph: **in-degree** (edges coming in) and **out-degree** (edges going out) |
| **Path** | A sequence of vertices where each consecutive pair is connected by an edge |
| **Simple path** | A path that doesn't repeat vertices |
| **Cycle** | A path that starts and ends at the same vertex (with at least one edge, no repeated edges) |
| **Connected component** | A maximal group of vertices where every pair is connected by some path |
| **Self-loop** | An edge from a vertex to itself |
| **Multigraph** | A graph allowing several edges between the same pair |

Handshake lemma: the sum of all degrees = `2E` (each edge adds 1 to two degrees).

## Types of graphs

| Type | Definition | Example |
|---|---|---|
| **Undirected** | Edges have no direction: `u — v` works both ways | Friendships, roads in both directions |
| **Directed (digraph)** | Edges have a direction: `u → v` doesn't imply `v → u` | Course prerequisites, Twitter follows |
| **Unweighted** | Every edge "costs" the same (1) | Grid moves, word ladder |
| **Weighted** | Each edge has a weight (cost, distance, time) | Flight prices, network delays |
| **Cyclic** | Contains at least one cycle | |
| **Acyclic** | Contains no cycle | |
| **DAG** | **D**irected **A**cyclic **G**raph. Has a topological order | Build systems, course schedules |
| **Connected** | (Undirected) every vertex reaches every other | |
| **Strongly connected** | (Directed) every vertex reaches every other *following the arrows* | |
| **Weakly connected** | (Directed) connected if you ignore the arrow directions | |
| **Complete** | Every pair of vertices has an edge: `E = V(V-1)/2` | Min Cost to Connect All Points (implicitly) |
| **Bipartite** | Vertices split into two sets with every edge going *between* the sets. Equivalent: **no odd-length cycle** | Matching jobs to people |
| **Tree** | Connected, acyclic, undirected. Always `E = V - 1`. Exactly one path between any two nodes | |
| **Forest** | A collection of trees (acyclic, maybe disconnected) | |
| **Sparse / dense** | Sparse: `E ≈ V`. Dense: `E ≈ V²` | |
| **Implicit graph** | Nodes and edges aren't given; you generate neighbours on the fly | Grid cells, word ladder words, lock combinations |

## Representations

### 1. Adjacency list (use this 95% of the time)

For each vertex, the list of its neighbours. Space O(V + E).

```java
List<List<Integer>> adj = new ArrayList<>();
for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
for (int[] e : edges) {
    adj.get(e[0]).add(e[1]);
    adj.get(e[1]).add(e[0]);     // only for UNDIRECTED graphs
}
```

**Weighted:** store pairs `int[] {neighbour, weight}`:

```java
List<List<int[]>> adj = new ArrayList<>();
for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
for (int[] e : edges) adj.get(e[0]).add(new int[] {e[1], e[2]});
```

> Watch out for **1-indexed** nodes (e.g. Network Delay Time uses `1..n`): allocate `n + 1` lists.

### 2. Adjacency matrix

`matrix[u][v] = 1` (or the weight) if there's an edge. Space O(V²). Edge lookup O(1).
Good for dense graphs and Floyd-Warshall. Number of Provinces gives you one directly.

### 3. Edge list

Just the list of `[u, v, w]`. Used by **Kruskal** (sort edges by weight) and **Bellman-Ford** (relax every edge).

| | Adjacency list | Adjacency matrix | Edge list |
|---|---|---|---|
| Space | O(V + E) | O(V²) | O(E) |
| Iterate neighbours of `u` | O(deg u) | O(V) | O(E) |
| Is `(u, v)` an edge? | O(deg u) | O(1) | O(E) |
| Best for | BFS, DFS, Dijkstra, topo sort | Dense graphs, Floyd-Warshall | Kruskal, Bellman-Ford |

## Grids are graphs

Each cell is a node; its neighbours are the adjacent cells. Use direction arrays:

```java
int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};               // 4 directions
// 8 directions: add {1,1}, {1,-1}, {-1,1}, {-1,-1}

for (int[] d : DIRS) {
    int nr = r + d[0], nc = c + d[1];
    if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;  // out of bounds
    if (grid[nr][nc] == WALL || visited[nr][nc]) continue;
    // ... visit (nr, nc)
}
```

Cell `(r, c)` ↔ single id `r * cols + c` when you need an integer id (Union-Find on grids).

## Which algorithm? Quick decision table

| Question | Algorithm |
|---|---|
| Can I reach X? How many components? | BFS or DFS (or Union-Find) |
| Shortest path, all edges weight 1 | **BFS** |
| Shortest path, weights 0 or 1 | **0-1 BFS** (deque) |
| Shortest path, non-negative weights | **Dijkstra** |
| Shortest path, negative weights / at most k edges | **Bellman-Ford** |
| Shortest paths between all pairs (V ≤ 400) | **Floyd-Warshall** |
| Order tasks with dependencies / detect a directed cycle | **Topological sort** (Kahn's BFS or DFS) |
| Detect an undirected cycle, dynamic connectivity | **Union-Find** or DFS with parent |
| Cheapest way to connect everything | **MST**: Kruskal or Prim |
| Edge/vertex whose removal disconnects | **Tarjan** bridges / articulation points |
| Groups where everyone reaches everyone (directed) | **SCC**: Kosaraju or Tarjan |
| Use every edge exactly once | **Euler path**: Hierholzer |
| Two-colour the graph | **Bipartite check** (BFS colouring) |
