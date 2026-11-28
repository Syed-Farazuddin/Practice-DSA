package solve.day10;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 10 · Q3 · Find Eventual Safe States · Medium
 * https://leetcode.com/problems/find-eventual-safe-states/
 *
 * A node is safe if every path starting from it ends at a terminal node (no outgoing edges).
 * Return all safe nodes in ascending order.
 *
 * Example 1:
 *   Input:  graph = [[1,2],[2,3],[5],[0],[5],[],[]]
 *   Output: [2,4,5,6]
 *   Why:    Nodes 5 and 6 are terminal. 2 and 4 only lead to 5. 0, 1, 3 are on the cycle 0 → 1 → 3
 *             → 0.
 *
 * Constraints:
 *   - 1 <= n <= 10^4
 *   - 0 <= graph[i].length <= n
 *   - graph[i] is sorted, no duplicates; self-loops are possible
 *
 * Hint (only after 25 min stuck): Unsafe = on or leading into a cycle. DFS with 3 colours, or Kahn
 * on the reversed graph.
 */
public class Q3_FindEventualSafeStates {

    public List<Integer> eventualSafeNodes(int[][] graph) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_FindEventualSafeStates();
        check(() -> s.eventualSafeNodes(new int[][] {{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}), list(2, 4, 5, 6), "example 1");
        check(() -> s.eventualSafeNodes(new int[][] {{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}), list(4), "example 2");
        check(() -> s.eventualSafeNodes(new int[][] {{}}), list(0), "one terminal node");
        check(() -> s.eventualSafeNodes(new int[][] {{0}}), list(), "self-loop is unsafe");
        check(() -> s.eventualSafeNodes(new int[][] {{}, {}, {}}), list(0, 1, 2), "all terminal");
        check(() -> s.eventualSafeNodes(new int[][] {{1}, {2}, {0}}), list(), "one big cycle → none");
        check(() -> s.eventualSafeNodes(new int[][] {{1}, {2}, {}}), list(0, 1, 2), "chain → all safe");
        check(() -> s.eventualSafeNodes(new int[][] {{1}, {1}, {}}), list(2), "leads into a self-loop");
        check(() -> s.eventualSafeNodes(new int[][] {{1, 2}, {2}, {3}, {}}), list(0, 1, 2, 3), "DAG");
        check(() -> s.eventualSafeNodes(new int[][] {{1, 3}, {2}, {1}, {}}),
                list(3), "0 can reach a cycle (1 ↔ 2) and a terminal");
        check(() -> s.eventualSafeNodes(new int[][] {{}, {0, 2, 3, 4}, {3}, {4}, {}}),
                list(0, 1, 2, 3, 4), "[[],[0,2,3,4],[3],[4],[]] → all");
        summary();
    }
}
