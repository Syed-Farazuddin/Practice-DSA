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
 * Example 1:
 *   Input:  head = [1,2,3,4,5], n = 2
 *   Output: [1,2,3,5]
 *   Why:    The 2nd node from the end is 4.
 *
 * Constraints:
 *   - 1 <= sz <= 30
 *   - 0 <= Node.val <= 100
 *   - 1 <= n <= sz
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
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(1, 2), 2)), list(2), "remove the head");
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(1, 2, 3, 4, 5), 5)),
                list(2, 3, 4, 5), "n = length: remove the head");
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(1, 2, 3, 4, 5), 1)), list(1, 2, 3, 4), "remove the tail");
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(1, 2, 3), 2)), list(1, 3), "middle of 3");
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(7, 7, 7, 7), 3)), list(7, 7, 7), "equal values");
        check(() -> ListNode.toList(s.removeNthFromEnd(ListNode.of(range(1, 31)), 15)),
                list(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30), "30 nodes, n = 15");
        summary();
    }
}
