package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Merge k Sorted Lists · Hard
 * https://leetcode.com/problems/merge-k-sorted-lists/
 *
 * Merge k sorted linked lists into one sorted list.
 *
 * Hint (only after 25 min stuck): Min-heap of the current head of each list (k-way merge), O(N log
 * k).
 */
public class MergeKSortedLists {

    public ListNode mergeKLists(ListNode[] lists) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new MergeKSortedLists();
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(1, 4, 5), ListNode.of(1, 3, 4), ListNode.of(2, 6)})),
                list(1, 1, 2, 3, 4, 4, 5, 6), "three lists");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {})), list(), "no lists");
        summary();
    }
}
