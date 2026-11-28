package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Clone Graph · Medium
 * https://leetcode.com/problems/clone-graph/
 *
 * Return a deep copy of a connected undirected graph, given one of its nodes.
 *
 * Example 1:
 *   Input:  adjList = [[2,4],[1,3],[2,4],[1,3]]
 *   Output: [[2,4],[1,3],[2,4],[1,3]]
 *   Why:    Node 1 links to 2 and 4, node 2 links to 1 and 3, and so on. The copy has the same
 *             shape but brand-new nodes.
 *
 * Example 2:
 *   Input:  adjList = [[]]
 *   Output: [[]]
 *   Why:    One node with no neighbours.
 *
 * Example 3:
 *   Input:  adjList = []
 *   Output: []
 *   Why:    Empty graph: return null.
 *
 * Constraints:
 *   - 0 <= number of nodes <= 100
 *   - 1 <= Node.val <= 100, values are unique
 *   - no repeated edges, no self-loops, the graph is connected
 *
 * Hint (only after 25 min stuck): DFS/BFS with a HashMap from original node to its copy.
 */
public class CloneGraph {

    public Node cloneGraph(Node node) {
        // TODO
        return null;
    }

    public static class Node {
        public int val;
        public List<Node> neighbors = new ArrayList<>();

        public Node(int val) {
            this.val = val;
        }
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CloneGraph();
        int[][][] shapes = {
                {{2, 4}, {1, 3}, {2, 4}, {1, 3}},           // 4-cycle
                {{}},                                       // one node, no neighbours
                {{2}, {1}},                                 // two nodes
                {{2, 3}, {1, 3}, {1, 2}},                   // triangle
                {{2}, {1, 3}, {2, 4}, {3, 5}, {4}},         // path of 5
                {{2, 3, 4, 5}, {1}, {1}, {1}, {1}},         // star
                {{2, 3, 4}, {1, 3, 4}, {1, 2, 4}, {1, 2, 3}}, // complete graph K4
        };
        String[] names = {"4-cycle", "one node", "two nodes", "triangle", "path of 5", "star", "complete graph K4"};
        for (int i = 0; i < shapes.length; i++) {
            Node original = build(shapes[i]);
            check(() -> describe(s.cloneGraph(original)), describe(original), "same shape: " + names[i]);
            check(() -> {
                Node copy = s.cloneGraph(original);
                return copy != null && copy != original && copy.val == original.val && sharesNothing(copy, original);
            }, true, "deep copy, no shared nodes: " + names[i]);
        }
        int[][] big = new int[100][];
        for (int i = 0; i < 100; i++) big[i] = new int[] {(i + 99) % 100 + 1, (i + 1) % 100 + 1}; // 100-node ring
        Node ring = build(big);
        check(() -> describe(s.cloneGraph(ring)), describe(ring), "same shape: 100-node ring");
        check(() -> sharesNothing(s.cloneGraph(ring), ring), true, "deep copy, no shared nodes: 100-node ring");
        check(() -> s.cloneGraph(null), null, "empty graph");
        summary();
    }

    /** True if no node reachable from copy is also reachable from original. */
    static boolean sharesNothing(Node copy, Node original) {
        Set<Node> originals = Collections.newSetFromMap(new IdentityHashMap<>());
        Deque<Node> stack = new ArrayDeque<>(List.of(original));
        while (!stack.isEmpty()) {
            Node n = stack.pop();
            if (originals.add(n)) stack.addAll(n.neighbors);
        }
        Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        stack.push(copy);
        while (!stack.isEmpty()) {
            Node n = stack.pop();
            if (originals.contains(n)) return false;
            if (seen.add(n)) stack.addAll(n.neighbors);
        }
        return true;
    }

    // ---------------------------------------------------------- helpers for the tests

    /** Builds a graph from LeetCode's adjacency format (node i + 1 has neighbours adj[i]) and returns node 1. */
    static Node build(int[][] adj) {
        Node[] nodes = new Node[adj.length + 1];
        for (int i = 1; i <= adj.length; i++) nodes[i] = new Node(i);
        for (int i = 1; i <= adj.length; i++) for (int v : adj[i - 1]) nodes[i].neighbors.add(nodes[v]);
        return nodes[1];
    }

    /** Adjacency of the graph reachable from node, as text. Also fails if a copy reuses an original node. */
    static String describe(Node start) {
        if (start == null) return "empty";
        Map<Integer, List<Integer>> adj = new TreeMap<>();
        Deque<Node> stack = new ArrayDeque<>(List.of(start));
        Set<Node> seen = new HashSet<>();
        while (!stack.isEmpty()) {
            Node n = stack.pop();
            if (!seen.add(n)) continue;
            List<Integer> list = new ArrayList<>();
            for (Node m : n.neighbors) {
                list.add(m.val);
                stack.push(m);
            }
            adj.put(n.val, list);
        }
        return adj.toString();
    }
}
