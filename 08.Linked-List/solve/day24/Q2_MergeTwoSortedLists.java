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
 * Example 1:
 *   Input:  list1 = [1,2,4], list2 = [1,3,4]
 *   Output: [1,1,2,3,4,4]
 *   Why:    Splice the nodes together in order.
 *
 * Constraints:
 *   - 0 <= number of nodes in each list <= 50
 *   - -100 <= Node.val <= 100
 *   - both lists are sorted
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
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4))),
                list(1, 1, 2, 3, 4, 4), "example 1");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(), ListNode.of())), list(), "both empty");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(), ListNode.of(0))), list(0), "one empty");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(5), ListNode.of())), list(5), "the other one empty");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(1, 2, 3), ListNode.of(4, 5, 6))),
                list(1, 2, 3, 4, 5, 6), "all of list1 first");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(4, 5, 6), ListNode.of(1, 2, 3))),
                list(1, 2, 3, 4, 5, 6), "all of list2 first");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(1, 3, 5, 7), ListNode.of(2, 4, 6, 8))),
                list(1, 2, 3, 4, 5, 6, 7, 8), "perfect interleave");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(2, 2, 2), ListNode.of(2, 2))), list(2, 2, 2, 2, 2), "all equal");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(-100, 0), ListNode.of(-50, 100))),
                list(-100, -50, 0, 100), "negatives");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(1), ListNode.of(2, 3, 4, 5, 6, 7))),
                list(1, 2, 3, 4, 5, 6, 7), "very different lengths");
        check(() -> ListNode.toList(s.mergeTwoLists(ListNode.of(range(-100, -50)), ListNode.of(range(-50, 0)))),
                list(-100, -99, -98, -97, -96, -95, -94, -93, -92, -91, -90, -89, -88, -87, -86, -85, -84, -83, -82, -81, -80, -79, -78, -77, -76, -75, -74, -73, -72, -71, -70, -69, -68, -67, -66, -65, -64, -63, -62, -61, -60, -59, -58, -57, -56, -55, -54, -53, -52, -51, -50, -49, -48, -47, -46, -45, -44, -43, -42, -41, -40, -39, -38, -37, -36, -35, -34, -33, -32, -31, -30, -29, -28, -27, -26, -25, -24, -23, -22, -21, -20, -19, -18, -17, -16, -15, -14, -13, -12, -11, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1), "50 + 50 nodes");
        summary();
    }
}
