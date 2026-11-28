package solve.day24;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 24 · Q4 · Reorder List · Medium
 * https://leetcode.com/problems/reorder-list/
 *
 * Reorder L0 → L1 → ... → Ln into L0 → Ln → L1 → Ln-1 → ... in place.
 *
 * Example 1:
 *   Input:  head = [1,2,3,4]
 *   Output: [1,4,2,3]
 *   Why:    L0, L3, L1, L2.
 *
 * Constraints:
 *   - 1 <= number of nodes <= 5 * 10^4
 *   - 1 <= Node.val <= 1000
 *
 * Hint (only after 25 min stuck): Find the middle, reverse the second half, then merge the two
 * halves alternately.
 */
public class Q4_ReorderList {

    public void reorderList(ListNode head) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_ReorderList();
        check(() -> {
            ListNode head = ListNode.of(1, 2, 3, 4);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(1, 4, 2, 3), "even length");
        check(() -> {
            ListNode head = ListNode.of(1, 2, 3, 4, 5);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(1, 5, 2, 4, 3), "odd length");
        check(() -> {
            ListNode head = ListNode.of(1);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(1), "one node");
        check(() -> {
            ListNode head = ListNode.of(1, 2);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(1, 2), "two nodes: unchanged");
        check(() -> {
            ListNode head = ListNode.of(1, 2, 3);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(1, 3, 2), "three nodes");
        check(() -> {
            ListNode head = ListNode.of(5, 5, 5, 5);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(5, 5, 5, 5), "equal values");
        check(() -> {
            ListNode head = ListNode.of(1, 2, 3, 4, 5, 6, 7, 8);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(1, 8, 2, 7, 3, 6, 4, 5), "8 nodes");
        check(() -> {
            ListNode head = ListNode.of(9, 8, 7, 6, 5, 4, 3);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(9, 3, 8, 4, 7, 5, 6), "descending, odd");
        check(() -> {
            ListNode head = ListNode.of(range(1, 50001));
            s.reorderList(head);
            return ListNode.toList(head).hashCode();
        }, 508727745, "50000 nodes");
        summary();
    }
}
