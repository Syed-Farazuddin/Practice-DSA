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
        summary();
    }
}
