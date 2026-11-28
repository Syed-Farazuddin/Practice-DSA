package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Copy List with Random Pointer · Medium
 * https://leetcode.com/problems/copy-list-with-random-pointer/
 *
 * Each node has next and random pointers. Return a deep copy.
 *
 * Hint (only after 25 min stuck): HashMap original → copy, or interleave copies into the list (A →
 * A' → B → B') for O(1) extra space.
 */
public class CopyListWithRandomPointer {

    public Node copyRandomList(Node head) {
        // TODO
        return null;
    }

    public static class Node {
        public int val;
        public Node next;
        public Node random;

        public Node(int val) {
            this.val = val;
        }
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CopyListWithRandomPointer();
        Node original = build(new int[][] {{7, -1}, {13, 0}, {11, 4}, {10, 2}, {1, 0}});
        check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links");
        check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original");
        summary();
    }

    // ---------------------------------------------------------- helpers for the tests

    /** {val, randomIndex} pairs; randomIndex -1 means null. */
    static Node build(int[][] spec) {
        Node[] nodes = new Node[spec.length];
        for (int i = 0; i < spec.length; i++) nodes[i] = new Node(spec[i][0]);
        for (int i = 0; i < spec.length; i++) {
            if (i + 1 < spec.length) nodes[i].next = nodes[i + 1];
            if (spec[i][1] >= 0) nodes[i].random = nodes[spec[i][1]];
        }
        return spec.length == 0 ? null : nodes[0];
    }

    static String encode(Node head) {
        List<Node> order = new ArrayList<>();
        for (Node n = head; n != null && order.size() < 1000; n = n.next) order.add(n);
        List<String> out = new ArrayList<>();
        for (Node n : order) out.add("[" + n.val + "," + (n.random == null ? "null" : order.indexOf(n.random)) + "]");
        return out.toString();
    }

    static boolean sharesNodes(Node copy, Node original) {
        Set<Node> originals = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Node n = original; n != null; n = n.next) originals.add(n);
        for (Node n = copy; n != null; n = n.next) {
            if (originals.contains(n) || (n.random != null && originals.contains(n.random))) return true;
        }
        return copy == null;
    }
}
