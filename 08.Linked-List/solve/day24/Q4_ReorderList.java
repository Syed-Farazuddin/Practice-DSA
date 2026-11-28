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
        }, list(1, 4, 2, 3), "4 nodes");
        check(() -> {
            ListNode head = ListNode.of(1, 2, 3, 4, 5);
            s.reorderList(head);
            return ListNode.toList(head);
        }, list(1, 5, 2, 4, 3), "5 nodes");
        summary();
    }
}
