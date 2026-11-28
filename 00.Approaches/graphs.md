# Approaches · Graphs

Every graph approach in the program: how to spot it, the core idea, a skeleton, and every problem that uses it.
Deep explanations live in [`02.Graphs/study/`](../02.Graphs/study/).

---

## G-1 · BFS / DFS traversal & connected components

**Spot it:** "is there a path", "how many groups/provinces", "copy the graph".

**Idea:** adjacency list + visited. Outer loop over nodes: each unvisited node starts a new component.

```java
List<List<Integer>> g = new ArrayList<>();
for (int i = 0; i < n; i++) g.add(new ArrayList<>());
for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
int comps = 0; boolean[] seen = new boolean[n];
for (int i = 0; i < n; i++) if (!seen[i]) { comps++; dfs(i, g, seen); }
```

**Used in:** [Find if Path Exists](../02.Graphs/solve/day08/Q1_FindIfPathExistsInGraph.java) · [Number of Provinces](../02.Graphs/solve/day08/Q3_NumberOfProvinces.java) · [Number of Islands](../02.Graphs/solve/day08/Q4_NumberOfIslands.java) · [Clone Graph](../02.Graphs/good_to_practice/CloneGraph.java)
**Study:** `02.Graphs/study/02-traversals-bfs-dfs.md`

---

## G-2 · Grid DFS (flood fill, island labelling)

**Spot it:** a 2D grid of cells; regions, islands, areas, colour changes.

**Idea:** a cell's neighbours come from a direction array. Mark visited by overwriting the cell. Return sizes from the DFS when needed; label islands with ids to reuse their sizes.

```java
static final int[][] DIRS = {{1,0},{-1,0},{0,1},{0,-1}};
int dfs(char[][] g, int r, int c) {
    if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return 0;
    g[r][c] = '0';
    int size = 1;
    for (int[] d : DIRS) size += dfs(g, r + d[0], c + d[1]);
    return size;
}
```

**Used in:** [Flood Fill](../02.Graphs/solve/day08/Q2_FloodFill.java) · [Number of Islands](../02.Graphs/solve/day08/Q4_NumberOfIslands.java) · [Max Area of Island](../02.Graphs/solve/day08/Q5_MaxAreaOfIsland.java) · [Making A Large Island](../02.Graphs/good_to_practice/MakingALargeIsland.java)
**Study:** `02.Graphs/study/02-traversals-bfs-dfs.md` · "Grid DFS: flood fill"

---

## G-3 · Multi-source BFS

**Spot it:** "minimum time for X to spread", "distance to the nearest Y", and there are **many** starting points.

**Idea:** put all sources in the queue at distance 0, then one normal BFS. Level = time / distance.

```java
Deque<int[]> q = new ArrayDeque<>();
for (cells) if (isSource) { q.add(new int[]{r, c}); dist[r][c] = 0; }
while (!q.isEmpty()) { int[] p = q.poll(); for (dir) if (unvisited) { dist[n] = dist[p] + 1; q.add(n); } }
```

**Used in:** [Rotting Oranges](../02.Graphs/solve/day09/Q1_RottingOranges.java) · [01 Matrix](../02.Graphs/solve/day09/Q2_ZeroOneMatrix.java)
**Study:** `02.Graphs/study/02-traversals-bfs-dfs.md` · "BFS"

---

## G-4 · Think backwards from the border / target

**Spot it:** "which cells can reach the edge / the ocean", "surrounded regions". Checking each cell forward is slow.

**Idea:** start the search from the border (or target) and reverse the move rule; everything reached is "connected to the border".

**Used in:** [Surrounded Regions](../02.Graphs/solve/day09/Q3_SurroundedRegions.java) · [Pacific Atlantic Water Flow](../02.Graphs/solve/day09/Q5_PacificAtlanticWaterFlow.java)
**Study:** `02.Graphs/study/02-traversals-bfs-dfs.md` · "\"Think backwards\" trick"

---

## G-5 · Bipartite check (2-colouring)

**Spot it:** "split into two groups so that no edge is inside a group", "possible bipartition", odd cycle detection.

**Idea:** BFS/DFS giving neighbours the opposite colour; conflict → not bipartite. Loop over all components.

**Used in:** [Is Graph Bipartite?](../02.Graphs/solve/day09/Q4_IsGraphBipartite.java)
**Study:** `02.Graphs/study/02-traversals-bfs-dfs.md` · "Bipartite check (2-colouring)"

---

## G-6 · Topological sort (Kahn) / directed cycle detection

**Spot it:** prerequisites, dependencies, build order, "is it possible to finish", ordering letters from sorted words.

**Idea:** indegree count; repeatedly remove nodes with indegree 0. Popped fewer than `n` → cycle.

```java
int[] indeg = new int[n];
for (int[] e : edges) { g.get(e[0]).add(e[1]); indeg[e[1]]++; }
Deque<Integer> q = new ArrayDeque<>();
for (int i = 0; i < n; i++) if (indeg[i] == 0) q.add(i);
List<Integer> order = new ArrayList<>();
while (!q.isEmpty()) { int u = q.poll(); order.add(u); for (int v : g.get(u)) if (--indeg[v] == 0) q.add(v); }
boolean hasCycle = order.size() < n;
```

**Used in:** [Course Schedule](../02.Graphs/solve/day10/Q1_CourseSchedule.java) · [Course Schedule II](../02.Graphs/solve/day10/Q2_CourseScheduleII.java) · [Find Eventual Safe States](../02.Graphs/solve/day10/Q3_FindEventualSafeStates.java) · [Alien Dictionary](../02.Graphs/solve/day10/Q5_AlienDictionary.java)
**Study:** `02.Graphs/study/03-cycles-and-topological-sort.md`

---

## G-7 · Leaf peeling

**Spot it:** "center of a tree", "minimum height roots", trimming leaves repeatedly.

**Idea:** Kahn on an undirected tree using degree 1; peel whole layers until ≤ 2 nodes remain.

**Used in:** [Minimum Height Trees](../02.Graphs/solve/day10/Q4_MinimumHeightTrees.java)
**Study:** `02.Graphs/study/03-cycles-and-topological-sort.md` · "Topological sort"

---

## G-8 · BFS shortest path (unweighted)

**Spot it:** "minimum number of steps/moves", all moves cost the same.

**Idea:** BFS; the first time you reach a node is with the shortest distance.

**Used in:** [Shortest Path in Binary Matrix](../02.Graphs/solve/day11/Q1_ShortestPathInBinaryMatrix.java) (and every G-3 / G-14 problem)
**Study:** `02.Graphs/study/04-shortest-paths.md` · "BFS (unweighted)"

---

## G-9 · Dijkstra (incl. minimax variant)

**Spot it:** weighted edges, non-negative, shortest/cheapest from one source. **Minimax**: a path's cost is its **max** edge/height ("minimum effort", "rising water").

**Idea:** priority queue by distance; skip stale entries. For minimax, replace `d + w` with `max(d, w)`.

```java
int[] dist = new int[n]; Arrays.fill(dist, INF); dist[src] = 0;
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
pq.add(new int[]{0, src});
while (!pq.isEmpty()) {
    int[] t = pq.poll(); int d = t[0], u = t[1];
    if (d > dist[u]) continue;
    for (int[] e : g.get(u)) { int nd = d + e[1]; if (nd < dist[e[0]]) { dist[e[0]] = nd; pq.add(new int[]{nd, e[0]}); } }
}
```

**Used in:** [Network Delay Time](../02.Graphs/solve/day11/Q2_NetworkDelayTime.java) · [Path With Minimum Effort](../02.Graphs/solve/day11/Q3_PathWithMinimumEffort.java) · [Swim in Rising Water](../02.Graphs/solve/day12/Q5_SwimInRisingWater.java)
**Study:** `02.Graphs/study/04-shortest-paths.md` · "Dijkstra"

---

## G-10 · Bellman-Ford (limited number of edges)

**Spot it:** "at most K stops/edges", or negative edge weights.

**Idea:** round `i` = best paths using ≤ `i` edges. Relax every edge from a **copy** of last round.

```java
for (int r = 0; r <= k; r++) {
    int[] tmp = dist.clone();
    for (int[] e : edges) if (dist[e[0]] != INF) tmp[e[1]] = Math.min(tmp[e[1]], dist[e[0]] + e[2]);
    dist = tmp;
}
```

**Used in:** [Cheapest Flights Within K Stops](../02.Graphs/solve/day11/Q4_CheapestFlightsWithinKStops.java)
**Study:** `02.Graphs/study/04-shortest-paths.md` · "Bellman-Ford"

---

## G-11 · Floyd-Warshall (all pairs)

**Spot it:** distances between **every** pair, `n ≤ ~400`.

```java
for (int k = 0; k < n; k++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++)
    d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
```

**Used in:** [City With the Smallest Number of Neighbors](../02.Graphs/solve/day11/Q5_FindTheCityWithTheSmallestNumberOfNeighbors.java)
**Study:** `02.Graphs/study/04-shortest-paths.md` · "Floyd-Warshall"

---

## G-12 · Union-Find (DSU)

**Spot it:** "are these connected", merging groups dynamically, redundant edge, number of components while edges arrive, grouping by shared keys.

```java
int[] p, sz;
int find(int x) { return p[x] == x ? x : (p[x] = find(p[x])); }
boolean union(int a, int b) {
    a = find(a); b = find(b); if (a == b) return false;
    if (sz[a] < sz[b]) { int t = a; a = b; b = t; }
    p[b] = a; sz[a] += sz[b]; return true;
}
```

**Used in:** [Redundant Connection](../02.Graphs/solve/day12/Q1_RedundantConnection.java) · [Operations to Make Network Connected](../02.Graphs/solve/day12/Q2_NumberOfOperationsToMakeNetworkConnected.java) · [Accounts Merge](../02.Graphs/solve/day12/Q3_AccountsMerge.java) · [Swim in Rising Water](../02.Graphs/solve/day12/Q5_SwimInRisingWater.java) (alt.)
**Study:** `02.Graphs/study/05-union-find-and-mst.md` · "Union-Find (DSU)"

---

## G-13 · Minimum Spanning Tree (Kruskal / Prim)

**Spot it:** connect all points/nodes with minimum total cost.

**Idea:** Kruskal = sort edges + DSU. Prim = grow from one node, always add the cheapest edge out (`O(n²)` array version for dense graphs).

**Used in:** [Min Cost to Connect All Points](../02.Graphs/solve/day12/Q4_MinCostToConnectAllPoints.java)
**Study:** `02.Graphs/study/05-union-find-and-mst.md` · "Minimum Spanning Tree (MST)"

---

## G-14 · BFS on an implicit graph

**Spot it:** nobody gives you edges: words differing by one letter, buses sharing stops, lock combinations.

**Idea:** define the node and generate neighbours on the fly. Remove/mark nodes when enqueued.

**Used in:** [Word Ladder](../02.Graphs/solve/day13/Q1_WordLadder.java) · [Bus Routes](../02.Graphs/good_to_practice/BusRoutes.java) · [Word Ladder II](../02.Graphs/good_to_practice/WordLadderII.java)
**Study:** `02.Graphs/study/cheat-sheet.md` · "Spot the hidden graph"

---

## G-15 · Strongly Connected Components (Kosaraju)

**Spot it:** directed graph, "groups where everyone reaches everyone".

**Idea:** DFS for finish order → reverse edges → DFS in reverse finish order; each tree is an SCC.

**Used in:** [Strongly Connected Components](../02.Graphs/solve/day13/Q2_StronglyConnectedComponents.java)
**Study:** `02.Graphs/study/06-advanced-graphs.md` · "Strongly Connected Components (SCC)"

---

## G-16 · Bridges / articulation points (Tarjan)

**Spot it:** "critical connection", "removing this edge/node disconnects the network".

**Idea:** DFS with `tin[]` and `low[]`; edge `(u, v)` is a bridge if `low[v] > tin[u]`.

**Used in:** [Critical Connections in a Network](../02.Graphs/solve/day13/Q3_CriticalConnectionsInANetwork.java)
**Study:** `02.Graphs/study/06-advanced-graphs.md` · "Bridges and articulation points (Tarjan)"

---

## G-17 · Euler path (Hierholzer)

**Spot it:** use every **edge** exactly once (tickets, dominoes, de Bruijn).

**Idea:** DFS consuming edges, add a node after its edges run out, reverse the result.

**Used in:** [Reconstruct Itinerary](../02.Graphs/solve/day13/Q4_ReconstructItinerary.java)
**Study:** `02.Graphs/study/06-advanced-graphs.md` · "Euler path and circuit"

---

## G-18 · 0-1 BFS

**Spot it:** edge weights are only 0 or 1 ("free if you follow the arrow, 1 to change it").

**Idea:** deque: weight 0 → `addFirst`, weight 1 → `addLast`. `O(V + E)`.

**Used in:** [Minimum Cost to Make a Valid Path](../02.Graphs/good_to_practice/MinimumCostToMakeValidPath.java)
**Study:** `02.Graphs/study/04-shortest-paths.md` · "0-1 BFS"

---

## G-19 · BFS over states

**Spot it:** the position alone isn't enough to describe the situation (keys collected, nodes visited, direction).

**Idea:** node = `(position, extra state)`; `seen[position][state]`.

**Used in:** [Shortest Path Visiting All Nodes](../02.Graphs/good_to_practice/ShortestPathVisitingAllNodes.java)
**Study:** `02.Graphs/study/06-advanced-graphs.md` · "BFS over states"

---

## G-20 · Longest path in a DAG

**Spot it:** prerequisites + durations, "minimum total time if parallel".

**Idea:** topological order; `finish[v] = time[v] + max(finish[prerequisites])`.

**Used in:** [Parallel Courses III](../02.Graphs/good_to_practice/ParallelCoursesIII.java)
**Study:** `02.Graphs/study/03-cycles-and-topological-sort.md` · "Topological sort"
