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
 * Example 1:
 *   Input:  head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
 *   Output: [[7,null],[13,0],[11,4],[10,2],[1,0]]
 *   Why:    Each pair is [val, index of the random node]. The copy has the same shape but brand-new
 *             nodes.
 *
 * Example 2:
 *   Input:  head = [[1,1],[2,1]]
 *   Output: [[1,1],[2,1]]
 *
 * Example 3:
 *   Input:  head = []
 *   Output: []
 *
 * Constraints:
 *   - 0 <= n <= 1000
 *   - -10^4 <= Node.val <= 10^4
 *   - random is null or points to a node in the list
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
        {
            Node original = build(new int[][] {{7, -1}, {13, 0}, {11, 4}, {10, 2}, {1, 0}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: LeetCode example 1");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: LeetCode example 1");
        }
        {
            Node original = build(new int[][] {{1, 1}, {2, 1}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: LeetCode example 2");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: LeetCode example 2");
        }
        {
            Node original = build(new int[][] {{3, -1}, {3, 0}, {3, -1}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: LeetCode example 3: duplicate values");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: LeetCode example 3: duplicate values");
        }
        {
            Node original = build(new int[][] {{5, -1}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: one node, random is null");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: one node, random is null");
        }
        {
            Node original = build(new int[][] {{5, 0}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: one node pointing to itself");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: one node pointing to itself");
        }
        {
            Node original = build(new int[][] {{1, -1}, {2, -1}, {3, -1}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: every random is null");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: every random is null");
        }
        {
            Node original = build(new int[][] {{1, 3}, {2, 3}, {3, 3}, {4, 3}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: every random points to the last node");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: every random points to the last node");
        }
        {
            Node original = build(new int[][] {{1, -1}, {2, 0}, {3, 1}, {4, 2}});
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: randoms point backwards");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: randoms point backwards");
        }
        {
            int[][] big = new int[1000][];
            for (int i = 0; i < 1000; i++) big[i] = new int[] {i, (i * 7) % 1000};
            Node original = build(big);
            check(() -> encode(s.copyRandomList(original)), encode(original), "same values and random links: 1000 nodes");
            check(() -> sharesNodes(s.copyRandomList(original), original), false, "no node is shared with the original: 1000 nodes");
        }
        check(() -> s.copyRandomList(null), null, "empty list → null");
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
