package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Remove Nth Node From End of List · Medium
 * https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 *
 * Remove the nth node from the end in one pass.
 *
 * Hint (only after 25 min stuck): Move fast n steps ahead, then move both until fast reaches the
 * end. Use a dummy head.
 */
public class RemoveNthNodeFromEndOfList {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new RemoveNthNodeFromEndOfList();
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(1, 2, 3, 4, 5), 2)), list(1, 2, 3, 5), "n = 2");
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(1), 1)), list(), "only node");
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(1, 2), 1)), list(1), "last node");
        summary();
    }
}
