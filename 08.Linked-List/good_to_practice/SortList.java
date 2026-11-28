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
 * Example 1:
 *   Input:  head = [4,2,1,3]
 *   Output: [1,2,3,4]
 *
 * Example 2:
 *   Input:  head = [-1,5,3,4,0]
 *   Output: [-1,0,3,4,5]
 *
 * Constraints:
 *   - 0 <= number of nodes <= 5 * 10^4
 *   - -10^5 <= Node.val <= 10^5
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
        check(() -> ListNode.toList(s.sortList(ListNode.of(1))), list(1), "one node");
        check(() -> ListNode.toList(s.sortList(ListNode.of(2, 1))), list(1, 2), "two nodes");
        check(() -> ListNode.toList(s.sortList(ListNode.of(1, 2, 3, 4))), list(1, 2, 3, 4), "already sorted");
        check(() -> ListNode.toList(s.sortList(ListNode.of(5, 4, 3, 2, 1))), list(1, 2, 3, 4, 5), "reverse sorted");
        check(() -> ListNode.toList(s.sortList(ListNode.of(3, 1, 3, 1, 3))), list(1, 1, 3, 3, 3), "duplicates");
        check(() -> ListNode.toList(s.sortList(ListNode.of(100000, -100000, 0))), list(-100000, 0, 100000), "extreme values");
        check(() -> ListNode.toList(s.sortList(ListNode.of(rand(50000, -100000, 100000, 12)))).hashCode(),
                1016251403, "50000 random nodes (O(n^2) is too slow)");
        summary();
    }
}
