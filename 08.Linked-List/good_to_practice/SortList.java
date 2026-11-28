package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Sort List · Medium
 * https://leetcode.com/problems/sort-list/
 *
 * Sort the linked list in O(n log n) time.
 *
 * Hint (only after 25 min stuck): Merge sort: split at the middle (slow/fast), sort both halves,
 * merge.
 */
public class SortList {

    public ListNode sortList(ListNode head) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new SortList();
        check(() -> ListNode.toList(s.sortList(ListNode.of(4, 2, 1, 3))), list(1, 2, 3, 4), "4 nodes");
        check(() -> ListNode.toList(s.sortList(ListNode.of(-1, 5, 3, 4, 0))), list(-1, 0, 3, 4, 5), "5 nodes");
        check(() -> ListNode.toList(s.sortList(ListNode.of())), list(), "empty");
        summary();
    }
}
