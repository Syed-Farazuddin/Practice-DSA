# Union-Find (Disjoint Set Union) and Minimum Spanning Trees

## Union-Find (DSU)

Keeps track of which elements are in the same group, with two operations:
- `find(x)`: the representative (root) of x's group,
- `union(a, b)`: merge the two groups.

With **path compression** + **union by rank/size**, both run in **O(α(n))**, effectively constant.

```java
class DSU {
    int[] parent, size;
    int components;

    DSU(int n) {
        parent = new int[n];
        size = new int[n];
        components = n;
        for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
    }

    int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);   // path compression
        return parent[x];
    }

    boolean union(int a, int b) {                           // false if already in the same set
        int ra = find(a), rb = find(b);
        if (ra == rb) return false;
        if (size[ra] < size[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;                                    // attach the smaller tree under the bigger one
        size[ra] += size[rb];
        components--;
        return true;
    }
}
```

**Write this from memory before Day 12.** It's 25 lines and appears in many interviews.

### When to reach for DSU

| Problem | Use |
|---|---|
| Redundant Connection | The first edge where `union` returns false closes a cycle |
| Number of Operations to Make Network Connected | `components - 1` (if `edges >= n - 1`) |
| Accounts Merge | Union all emails of one account; group emails by root |
| Number of Provinces / Islands | Count components (DFS also works) |
| Making A Large Island | Component ids + sizes |
| Swim in Rising Water | Add cells in increasing height order; stop when the corners connect |
| Kruskal's MST | Skip edges whose endpoints are already connected |

DSU shines when edges **arrive over time** (online connectivity). DFS needs the whole graph up front.

## Minimum Spanning Tree (MST)

A **spanning tree** of a connected, undirected, weighted graph connects all `V` vertices with exactly `V - 1` edges
and no cycle. The **minimum** spanning tree has the smallest total weight.

### Kruskal: edges, sorted, plus DSU

1. Sort all edges by weight.
2. Take each edge if it connects two different components (`union` returns true).
3. Stop after `V - 1` edges.

```java
int kruskal(int n, int[][] edges) {                  // {u, v, w}
    Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
    DSU dsu = new DSU(n);
    int cost = 0, used = 0;
    for (int[] e : edges) {
        if (dsu.union(e[0], e[1])) {
            cost += e[2];
            if (++used == n - 1) break;
        }
    }
    return cost;
}
```

**O(E log E).** Best for sparse graphs given as an edge list.

### Prim: grow from one node with a min-heap

1. Start from any node; push its edges into a min-heap.
2. Pop the cheapest edge leading to a node **not yet in the tree**; add that node; push its edges.
3. Repeat until all nodes are in.

```java
int prim(List<List<int[]>> adj) {                    // adj: {to, weight}
    int n = adj.size(), cost = 0, count = 0;
    boolean[] inTree = new boolean[n];
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));  // {node, weight}
    pq.add(new int[] {0, 0});
    while (!pq.isEmpty() && count < n) {
        int[] cur = pq.poll();
        if (inTree[cur[0]]) continue;
        inTree[cur[0]] = true;
        cost += cur[1];
        count++;
        for (int[] e : adj.get(cur[0])) if (!inTree[e[0]]) pq.add(e);
    }
    return cost;
}
```

**O(E log V).** Best for dense graphs. For a **complete** graph (Min Cost to Connect All Points), the O(V²)
array version of Prim (no heap: scan for the closest unvisited node each time) is simplest and fastest.

### Kruskal vs Prim

| | Kruskal | Prim |
|---|---|---|
| Thinks in | edges | vertices |
| Needs | sorted edge list + DSU | adjacency list + min-heap |
| Best for | sparse graphs | dense / complete graphs |
