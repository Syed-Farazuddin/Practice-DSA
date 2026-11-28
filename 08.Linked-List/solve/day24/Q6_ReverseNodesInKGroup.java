package solve.day24;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 24 · Q6 · Reverse Nodes in k-Group · Hard
 * https://leetcode.com/problems/reverse-nodes-in-k-group/
 *
 * Reverse the nodes k at a time; a final group shorter than k stays as it is.
 *
 * Example 1:
 *   Input:  head = [1,2,3,4,5], k = 2
 *   Output: [2,1,4,3,5]
 *   Why:    [1,2] → [2,1], [3,4] → [4,3], and 5 is a short group so it stays.
 *
 * Constraints:
 *   - 1 <= k <= n <= 5000
 *   - 0 <= Node.val <= 1000
 *
 * Hint (only after 25 min stuck): Check that k nodes remain, reverse them, reconnect with the
 * previous group's tail, repeat.
 */
public class Q6_ReverseNodesInKGroup {

    public ListNode reverseKGroup(ListNode head, int k) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q6_ReverseNodesInKGroup();
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 2)), list(2, 1, 4, 3, 5), "k = 2");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 3)), list(3, 2, 1, 4, 5), "k = 3");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 1)), list(1, 2, 3, 4, 5), "k = 1: unchanged");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2, 3, 4, 5), 5)),
                list(5, 4, 3, 2, 1), "k = n: reverse everything");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1), 1)), list(1), "one node");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2), 2)), list(2, 1), "two nodes, k = 2");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2, 3, 4, 5, 6), 2)),
                list(2, 1, 4, 3, 6, 5), "exact multiple of k");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2, 3, 4, 5, 6), 3)),
                list(3, 2, 1, 6, 5, 4), "two full groups of 3");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(1, 2, 3, 4, 5, 6, 7), 4)),
                list(4, 3, 2, 1, 5, 6, 7), "one full group + remainder of 3");
        check(() -> ListNode.toList(s.reverseKGroup(ListNode.of(range(1, 5001)), 7)).hashCode(), 1913620805, "5000 nodes, k = 7");
        summary();
    }
}
