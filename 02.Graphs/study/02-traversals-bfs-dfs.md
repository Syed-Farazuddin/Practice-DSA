# Graph Traversals: BFS and DFS

Both visit every reachable vertex once: **O(V + E)** time, **O(V)** extra space.
The only difference is the order: BFS goes **level by level** (queue), DFS goes **as deep as possible first** (stack / recursion).

## BFS (Breadth-First Search)

```java
List<Integer> bfs(List<List<Integer>> adj, int start) {
    boolean[] visited = new boolean[adj.size()];
    Queue<Integer> queue = new ArrayDeque<>();
    List<Integer> order = new ArrayList<>();
    queue.add(start);
    visited[start] = true;                  // mark when ADDING, not when polling
    while (!queue.isEmpty()) {
        int u = queue.poll();
        order.add(u);
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                visited[v] = true;
                queue.add(v);
            }
        }
    }
    return order;
}
```

> **Mark visited when you push**, not when you pop. Otherwise the same node is pushed many times
> (correct answer but much slower, sometimes TLE).

### BFS level by level (distances)

```java
int steps = 0;
while (!queue.isEmpty()) {
    int size = queue.size();                // everything currently queued = one level
    for (int i = 0; i < size; i++) {
        int u = queue.poll();
        if (u == target) return steps;
        for (int v : adj.get(u)) if (!visited[v]) { visited[v] = true; queue.add(v); }
    }
    steps++;
}
```

**Key property:** in an **unweighted** graph, the first time BFS reaches a node is along a **shortest path**.

### Multi-source BFS

Push **all sources at distance 0** before starting. Each cell then gets its distance to the *nearest* source in one pass.

Used in: Rotting Oranges (all rotten oranges at time 0), 01 Matrix (all zeros), Walls and Gates, "distance to nearest X".

## DFS (Depth-First Search)

```java
void dfs(int u, List<List<Integer>> adj, boolean[] visited) {
    visited[u] = true;
    // pre-order work here
    for (int v : adj.get(u))
        if (!visited[v]) dfs(v, adj, visited);
    // post-order work here (e.g. topological sort pushes u here)
}
```

Iterative DFS with an explicit stack (avoids `StackOverflowError` on very deep graphs):

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(start);
while (!stack.isEmpty()) {
    int u = stack.pop();
    if (visited[u]) continue;
    visited[u] = true;
    for (int v : adj.get(u)) if (!visited[v]) stack.push(v);
}
```

## Counting connected components

```java
int components = 0;
for (int i = 0; i < n; i++) {
    if (!visited[i]) {
        components++;
        dfs(i, adj, visited);     // marks the whole component
    }
}
```

Number of Provinces, Number of Islands (on a grid) and Number of Operations to Make Network Connected all use this.

## Grid DFS: flood fill

```java
void sink(char[][] grid, int r, int c) {
    if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] != '1') return;
    grid[r][c] = '0';                       // mark visited by changing the cell itself
    sink(grid, r + 1, c);
    sink(grid, r - 1, c);
    sink(grid, r, c + 1);
    sink(grid, r, c - 1);
}
```

To get the **size** of a component (Max Area of Island), return `1 + sum of the four recursive calls`.

## "Think backwards" trick

When asking "which cells can reach the border/ocean?", run the search **from** the border instead:
- **Surrounded Regions:** DFS from border `O`s, mark them safe, flip the rest.
- **Pacific Atlantic:** DFS *uphill* from each ocean's edge; the answer is the intersection.

## Bipartite check (2-colouring)

```java
int[] color = new int[n];                   // 0 = uncoloured, 1 / -1 = the two colours
for (int s = 0; s < n; s++) {               // the graph may be disconnected
    if (color[s] != 0) continue;
    Queue<Integer> q = new ArrayDeque<>(List.of(s));
    color[s] = 1;
    while (!q.isEmpty()) {
        int u = q.poll();
        for (int v : graph[u]) {
            if (color[v] == 0) { color[v] = -color[u]; q.add(v); }
            else if (color[v] == color[u]) return false;   // same colour on both ends
        }
    }
}
return true;
```

## BFS vs DFS: which one?

| Need | Use |
|---|---|
| Shortest path in an unweighted graph | BFS |
| Levels / minimum number of steps / "minutes until" | BFS |
| Visit everything, count components | Either (DFS is shorter to write) |
| Topological sort, cycle detection in directed graphs | DFS (or Kahn's BFS) |
| Path existence with backtracking (all paths) | DFS |
| Bridges, articulation points, SCC | DFS (discovery times) |
| Very deep graph (100k nodes in a line) | BFS or iterative DFS (recursion may overflow) |
