# Shortest Path Algorithms

| Algorithm | Graph | Weights | Time | Finds |
|---|---|---|---|---|
| **BFS** | any | all equal (1) | O(V + E) | single source |
| **0-1 BFS** | any | 0 or 1 | O(V + E) | single source |
| **Dijkstra** | any | **non-negative** | O((V + E) log V) | single source |
| **Bellman-Ford** | any | may be negative | O(V · E) | single source + detects negative cycles |
| **DAG relaxation** | DAG only | any | O(V + E) | single source |
| **Floyd-Warshall** | any | may be negative (no negative cycles) | O(V³) | **all pairs** |

## BFS (unweighted)

See [`02-traversals-bfs-dfs.md`](02-traversals-bfs-dfs.md). `dist[v] = dist[u] + 1` the first time `v` is reached.

## 0-1 BFS

Edges cost 0 or 1. Use a **deque**: push to the **front** for a 0-edge, to the **back** for a 1-edge.
The deque stays sorted by distance, like a free priority queue.

```java
Deque<int[]> dq = new ArrayDeque<>();
dist[start] = 0;
dq.add(new int[] {start, 0});
while (!dq.isEmpty()) {
    int[] cur = dq.pollFirst();
    int u = cur[0];
    if (cur[1] > dist[u]) continue;
    for (Edge e : adj.get(u)) {
        int nd = dist[u] + e.w;
        if (nd < dist[e.to]) {
            dist[e.to] = nd;
            if (e.w == 0) dq.addFirst(new int[] {e.to, nd});
            else dq.addLast(new int[] {e.to, nd});
        }
    }
}
```

Used in: Minimum Cost to Make at Least One Valid Path (follow the arrow = 0, change it = 1).

## Dijkstra

Greedy: always expand the unvisited node with the **smallest known distance**. Once popped, its distance is final,
which is only true if no edge is negative.

```java
int[] dijkstra(List<List<int[]>> adj, int src) {      // adj: {to, weight}
    int n = adj.size();
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src] = 0;
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));  // {node, dist}
    pq.add(new int[] {src, 0});
    while (!pq.isEmpty()) {
        int[] cur = pq.poll();
        int u = cur[0], d = cur[1];
        if (d > dist[u]) continue;                     // stale entry: skip ("lazy deletion")
        for (int[] e : adj.get(u)) {
            int v = e[0], nd = d + e[1];
            if (nd < dist[v]) {
                dist[v] = nd;
                pq.add(new int[] {v, nd});
            }
        }
    }
    return dist;
}
```

Variations:
- **Path With Minimum Effort / Swim in Rising Water:** the cost of a path is the **max** edge, not the sum: use `Math.max(d, edge)` instead of `d + edge`. Dijkstra still works because the cost never decreases along a path.
- **Grid Dijkstra:** the node is `(r, c)`; push `{dist, r, c}`.
- **Number of ways to arrive with the shortest time:** keep `ways[v]`; on `nd < dist[v]` set `ways[v] = ways[u]`, on `nd == dist[v]` add.

**Why not negative edges?** Dijkstra finalises a node when it's popped. A later negative edge could make that node
cheaper, but it's already finalised.

## Bellman-Ford

Relax **every edge** `V - 1` times. After round `k`, `dist` is correct for all shortest paths using at most `k` edges.

```java
int[] dist = new int[n];
Arrays.fill(dist, Integer.MAX_VALUE);
dist[src] = 0;
for (int round = 0; round < n - 1; round++)
    for (int[] e : edges)                              // {from, to, weight}
        if (dist[e[0]] != Integer.MAX_VALUE && dist[e[0]] + e[2] < dist[e[1]])
            dist[e[1]] = dist[e[0]] + e[2];
// one more round: if anything still improves → negative cycle
```

**Cheapest Flights Within K Stops:** at most `k` stops = at most `k + 1` edges → run `k + 1` rounds, and relax
from a **copy** of the previous round's `dist` so one round can't chain several edges.

## Floyd-Warshall

All pairs. Try every vertex `k` as an intermediate stop:

```java
// dist[i][j] = edge weight, 0 on the diagonal, INF if there is no edge
for (int k = 0; k < n; k++)                            // k MUST be the outer loop
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++)
            if (dist[i][k] + dist[k][j] < dist[i][j])
                dist[i][j] = dist[i][k] + dist[k][j];
```

Use `INF = (int) 1e9` (not `MAX_VALUE`) so `INF + INF` doesn't overflow.
A negative value on the diagonal afterwards = a negative cycle.

## Choosing

1. Unweighted? → BFS.
2. Weights 0/1? → 0-1 BFS.
3. Non-negative weights? → Dijkstra.
4. Negative weights, or a limit on the number of edges? → Bellman-Ford.
5. All pairs and V ≤ ~400? → Floyd-Warshall.
