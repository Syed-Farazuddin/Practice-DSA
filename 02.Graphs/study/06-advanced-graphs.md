# Advanced Graph Algorithms

## Bridges and articulation points (Tarjan)

- **Bridge:** an edge whose removal increases the number of connected components.
- **Articulation point (cut vertex):** a vertex whose removal does the same.

DFS once, recording for each vertex:
- `tin[u]`: when DFS first discovered `u` (a timer),
- `low[u]`: the smallest `tin` reachable from `u`'s subtree using **at most one back edge**.

```java
int timer = 0;
void dfs(int u, int parent, List<List<Integer>> adj, int[] tin, int[] low, boolean[] visited,
         List<List<Integer>> bridges) {
    visited[u] = true;
    tin[u] = low[u] = timer++;
    for (int v : adj.get(u)) {
        if (v == parent) continue;
        if (visited[v]) {
            low[u] = Math.min(low[u], tin[v]);          // back edge
        } else {
            dfs(v, u, adj, tin, low, visited, bridges);
            low[u] = Math.min(low[u], low[v]);
            if (low[v] > tin[u]) bridges.add(List.of(u, v));   // v can't reach u or above without (u, v)
        }
    }
}
```

**Articulation point:** `u` (not the root) is one if some child `v` has `low[v] >= tin[u]`. The root is one if it has 2+ DFS children.

Problem: Critical Connections in a Network.

## Strongly Connected Components (SCC)

In a **directed** graph, an SCC is a maximal set of vertices where every vertex reaches every other.
Collapsing each SCC into one node always gives a DAG.

### Kosaraju's algorithm (3 steps)

1. DFS the graph; push each vertex onto a stack when it **finishes** (post-order).
2. **Reverse** every edge.
3. Pop vertices from the stack; each DFS on the reversed graph from an unvisited vertex marks exactly one SCC.

```java
int kosaraju(int n, List<List<Integer>> adj) {
    boolean[] visited = new boolean[n];
    Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < n; i++) if (!visited[i]) fillOrder(i, adj, visited, stack);

    List<List<Integer>> rev = new ArrayList<>();
    for (int i = 0; i < n; i++) rev.add(new ArrayList<>());
    for (int u = 0; u < n; u++) for (int v : adj.get(u)) rev.get(v).add(u);

    Arrays.fill(visited, false);
    int count = 0;
    while (!stack.isEmpty()) {
        int u = stack.pop();
        if (!visited[u]) { count++; mark(u, rev, visited); }
    }
    return count;
}

void fillOrder(int u, List<List<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
    visited[u] = true;
    for (int v : adj.get(u)) if (!visited[v]) fillOrder(v, adj, visited, stack);
    stack.push(u);                                     // after all descendants
}

void mark(int u, List<List<Integer>> rev, boolean[] visited) {
    visited[u] = true;
    for (int v : rev.get(u)) if (!visited[v]) mark(v, rev, visited);
}
```

**Why it works:** the vertex that finishes last belongs to a "source" SCC. In the reversed graph that SCC becomes a
"sink", so a DFS from it can't leak into other SCCs.

**Tarjan's SCC** does it in one DFS with `tin`/`low` and a stack; Kosaraju is easier to remember.

## Euler path and circuit

- **Euler path:** uses every **edge** exactly once.
- **Euler circuit:** an Euler path that starts and ends at the same vertex.

| | Undirected | Directed |
|---|---|---|
| Circuit exists | every vertex has even degree | in-degree = out-degree for every vertex |
| Path exists | exactly 0 or 2 vertices of odd degree | one vertex has out = in + 1 (start), one has in = out + 1 (end), all others equal |

(Plus: all edges belong to one connected component.)

### Hierholzer's algorithm

DFS that **removes** each edge as it walks it, and adds a vertex to the answer **after** all its edges are used.
Reverse at the end.

```java
void visit(String u, Map<String, PriorityQueue<String>> graph, LinkedList<String> route) {
    PriorityQueue<String> next = graph.get(u);
    while (next != null && !next.isEmpty()) visit(next.poll(), graph, route);
    route.addFirst(u);                                 // add at the front = reversed post-order
}
```

Reconstruct Itinerary: a min-heap of destinations makes the route lexicographically smallest.

## BFS over states

When the "node" needs more information than a vertex id, make the state a tuple and BFS over states:

| Problem | State |
|---|---|
| Shortest Path Visiting All Nodes | `(node, visitedMask)` |
| Shortest path with k obstacle removals | `(r, c, removalsLeft)` |
| Open the Lock | the 4-digit string |
| Bus Routes | bus index (BFS over buses, not stops) |

Visited is then `boolean[node][mask]` or a `Set<String>` of encoded states.
