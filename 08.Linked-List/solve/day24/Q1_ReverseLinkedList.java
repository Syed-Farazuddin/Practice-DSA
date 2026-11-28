package solve.day24;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 24 · Q1 · Reverse Linked List · Easy
 * https://leetcode.com/problems/reverse-linked-list/
 *
 * Reverse the list and return the new head. Do it iteratively, then recursively.
 *
 * Hint (only after 25 min stuck): prev = null; for each node: save next, point node to prev, move
 * on.
 */
public class Q1_ReverseLinkedList {

    public ListNode reverseList(ListNode head) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_ReverseLinkedList();
        check(() -> ListNode.toList(s.reverseList(ListNode.of(1, 2, 3, 4, 5))), list(5, 4, 3, 2, 1), "5 nodes");
        check(() -> ListNode.toList(s.reverseList(ListNode.of(1, 2))), list(2, 1), "2 nodes");
        check(() -> ListNode.toList(s.reverseList(ListNode.of())), list(), "empty");
        summary();
    }
}
