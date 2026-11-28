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
        Node original = build(new int[][] {{2, 4}, {1, 3}, {2, 4}, {1, 3}});
        check(() -> describe(s.cloneGraph(original)), describe(original), "same shape: 4-cycle");
        check(() -> {
            Node copy = s.cloneGraph(original);
            return copy != null && copy != original && copy.neighbors.get(0) != original.neighbors.get(0);
        }, true, "returns new nodes, not the original ones");
        check(() -> s.cloneGraph(null), null, "empty graph");
        summary();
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
