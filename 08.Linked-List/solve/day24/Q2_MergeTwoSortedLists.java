package solve.day24;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 24 · Q2 · Merge Two Sorted Lists · Easy
 * https://leetcode.com/problems/merge-two-sorted-lists/
 *
 * Merge two sorted lists into one sorted list.
 *
 * Hint (only after 25 min stuck): A dummy head node removes all the special cases.
 */
public class Q2_MergeTwoSortedLists {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_MergeTwoSortedLists();
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4))), list(1, 1, 2, 3, 4, 4), "example 1");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(), ListNode.of())), list(), "both empty");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(), ListNode.of(0))), list(0), "one empty");
        summary();
    }
}
