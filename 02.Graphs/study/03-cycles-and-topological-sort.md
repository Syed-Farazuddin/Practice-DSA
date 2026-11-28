# Cycle Detection and Topological Sort

## Cycle detection in an UNDIRECTED graph

### DFS with a parent

In an undirected graph each edge appears twice (`u—v` and `v—u`), so going back to your parent isn't a cycle.
A visited neighbour that is **not** your parent means a cycle.

```java
boolean hasCycle(int u, int parent, List<List<Integer>> adj, boolean[] visited) {
    visited[u] = true;
    for (int v : adj.get(u)) {
        if (!visited[v]) {
            if (hasCycle(v, u, adj, visited)) return true;
        } else if (v != parent) {
            return true;
        }
    }
    return false;
}
```

### Union-Find

Process edges one by one: if both ends are already in the same set, this edge closes a cycle.
(Redundant Connection.) See [`05-union-find-and-mst.md`](05-union-find-and-mst.md).

## Cycle detection in a DIRECTED graph

The parent trick does **not** work here. Track which nodes are on the **current DFS path** (3 colours):

| State | Meaning |
|---|---|
| 0 (white) | Not visited |
| 1 (grey) | On the current recursion path |
| 2 (black) | Fully processed, no cycle through it |

Reaching a **grey** node = a back edge = a cycle.

```java
boolean hasCycle(int u, List<List<Integer>> adj, int[] state) {
    state[u] = 1;
    for (int v : adj.get(u)) {
        if (state[v] == 1) return true;                     // back edge
        if (state[v] == 0 && hasCycle(v, adj, state)) return true;
    }
    state[u] = 2;
    return false;
}
```

**Find Eventual Safe States** uses the same colours: a node is safe if it ends black (never on or leading to a cycle).

## Topological sort

A **topological order** of a DAG lists the vertices so that every edge `u → v` has `u` before `v`.
It exists **if and only if** the graph has no directed cycle. There can be many valid orders.

### Kahn's algorithm (BFS on in-degrees): the one to know by heart

1. Compute the in-degree of every node.
2. Queue every node with in-degree 0 (nothing depends on it).
3. Pop `u`, append it to the order, and decrement the in-degree of each neighbour; when one reaches 0, queue it.
4. If the order has fewer than `V` nodes, the graph has a cycle.

```java
int[] topoSort(int n, int[][] edges) {            // edge = {from, to}
    List<List<Integer>> adj = new ArrayList<>();
    for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    int[] indegree = new int[n];
    for (int[] e : edges) {
        adj.get(e[0]).add(e[1]);
        indegree[e[1]]++;
    }
    Queue<Integer> q = new ArrayDeque<>();
    for (int i = 0; i < n; i++) if (indegree[i] == 0) q.add(i);
    int[] order = new int[n];
    int idx = 0;
    while (!q.isEmpty()) {
        int u = q.poll();
        order[idx++] = u;
        for (int v : adj.get(u)) if (--indegree[v] == 0) q.add(v);
    }
    return idx == n ? order : new int[0];         // fewer than n → cycle
}
```

> **Course Schedule:** `[a, b]` means "take b before a", so the edge is `b → a`. Getting the direction backwards
> is the #1 bug.

### DFS-based topological sort

Run DFS; push a node onto a stack **after** all its neighbours are done (post-order). The reversed post-order is
a topological order. Combine it with the 3-colour check to detect cycles at the same time.

### Applications

| Problem | How |
|---|---|
| Course Schedule I / II | Kahn; check `count == n` / return the order |
| Alien Dictionary | Edges from the first differing letter of adjacent words, then Kahn. Invalid if a longer word comes before its own prefix |
| Parallel Courses III | Longest path in a DAG: process in topological order, `finish[v] = time[v] + max(finish[u])` over prerequisites `u` |
| Minimum Height Trees | Kahn-like leaf trimming on an undirected tree (degree 1 = leaf); the last 1-2 nodes are the centres |
| Sort Items by Groups | Two-level topological sort: groups, then items inside each group |
| Shortest path in a DAG | Relax edges in topological order: O(V + E), works with negative weights |
