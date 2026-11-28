# Day 11 · Hints · Shortest paths

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Shortest Path in Binary Matrix · [`Q1_ShortestPathInBinaryMatrix.java`](../solve/day11/Q1_ShortestPathInBinaryMatrix.java)

<details><summary>Hint 1 · Nudge</summary>

Every move costs the same (1 cell). Which traversal reaches cells in order of distance?
</details>

<details><summary>Hint 2 · Approach</summary>

BFS: the first time you reach a cell is via a shortest path. **G-8 · BFS shortest path (unweighted)**.
</details>

<details><summary>Hint 3 · Almost there</summary>

**8** directions. Start or end blocked → `-1`. The answer counts cells, so the start has distance 1.
</details>

---

## Q2 · Network Delay Time · [`Q2_NetworkDelayTime.java`](../solve/day11/Q2_NetworkDelayTime.java)

<details><summary>Hint 1 · Nudge</summary>

Edges now have different weights, so BFS order is no longer distance order. When does the last node get the signal?
</details>

<details><summary>Hint 2 · Approach</summary>

Shortest distance from `k` to every node, then take the max. Non-negative weights → **G-9 · Dijkstra**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`PriorityQueue<int[]>` by distance. Pop `(d, u)`; if `d > dist[u]` skip (stale). Relax `dist[v] = d + w`. Any node still `INF` → `-1`. Nodes are 1-indexed.
</details>

---

## Q3 · Path With Minimum Effort · [`Q3_PathWithMinimumEffort.java`](../solve/day11/Q3_PathWithMinimumEffort.java)

<details><summary>Hint 1 · Nudge</summary>

A path's "cost" here is its single **biggest** step, not the sum. Does Dijkstra's greedy logic still work if you change how a path's cost is computed?
</details>

<details><summary>Hint 2 · Approach</summary>

Yes, because extending a path can never make its max smaller. Dijkstra with `newCost = max(cost, |h[a]-h[b]|)`. **G-9 · minimax Dijkstra**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`effort[r][c] = INF`, start 0. Return when you **pop** the bottom-right cell. (Alternative: binary search the answer + BFS.)
</details>

---

## Q4 · Cheapest Flights Within K Stops · [`Q4_CheapestFlightsWithinKStops.java`](../solve/day11/Q4_CheapestFlightsWithinKStops.java)

<details><summary>Hint 1 · Nudge</summary>

Plain Dijkstra may find the cheapest route that uses too many stops, and then throw away a pricier route with fewer stops. What does the limit really restrict?
</details>

<details><summary>Hint 2 · Approach</summary>

The number of **edges**: at most `k + 1`. Bellman-Ford's round `i` finds the best paths with at most `i` edges. **G-10 · Bellman-Ford (limited rounds)**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Run `k + 1` rounds. Each round: `tmp = dist.clone()`, relax every edge **from `dist`** into `tmp`, then `dist = tmp`. Copying stops one round from chaining two edges.
</details>

---

## Q5 · Find the City With the Smallest Number of Neighbors · [`Q5_FindTheCityWithTheSmallestNumberOfNeighbors.java`](../solve/day11/Q5_FindTheCityWithTheSmallestNumberOfNeighbors.java)

<details><summary>Hint 1 · Nudge</summary>

You need distances between **every pair** of cities, and `n <= 100`. What's the simplest all-pairs algorithm?
</details>

<details><summary>Hint 2 · Approach</summary>

**G-11 · Floyd-Warshall**, `O(n³)` = 1e6. (Dijkstra from each city also works.)
</details>

<details><summary>Hint 3 · Almost there</summary>

`dist[i][i] = 0`, edges both ways, rest `INF` (use `1e9`, not MAX_VALUE). Loop `k` **outermost**. Count reachable `j != i` within threshold; ties → the **larger** index (loop `i` upward, use `<=`).
</details>
