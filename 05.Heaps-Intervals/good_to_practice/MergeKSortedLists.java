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
 * Example 1:
 *   Input:  lists = [[1,4,5],[1,3,4],[2,6]]
 *   Output: [1,1,2,3,4,4,5,6]
 *   Why:    All values merged into one sorted list.
 *
 * Example 2:
 *   Input:  lists = []
 *   Output: []
 *   Why:    No lists at all.
 *
 * Example 3:
 *   Input:  lists = [[]]
 *   Output: []
 *   Why:    One list, and it is empty.
 *
 * Constraints:
 *   - 0 <= k <= 10^4
 *   - 0 <= lists[i].length <= 500
 *   - -10^4 <= values <= 10^4
 *   - each list is sorted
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
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of()})), list(), "one empty list");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(), ListNode.of(), ListNode.of()})),
                list(), "all lists empty");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(1, 2, 3)})), list(1, 2, 3), "one list");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(), ListNode.of(1)})),
                list(1), "empty and non-empty");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(5), ListNode.of(1), ListNode.of(3)})),
                list(1, 3, 5), "single-node lists");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(1, 1, 1), ListNode.of(1, 1)})),
                list(1, 1, 1, 1, 1), "duplicates");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(-10000, 0, 10000), ListNode.of(-5000, 5000)})),
                list(-10000, -5000, 0, 5000, 10000), "extreme values");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(1, 2, 3), ListNode.of(4, 5, 6), ListNode.of(7, 8, 9)})),
                list(1, 2, 3, 4, 5, 6, 7, 8, 9), "already in order list by list");
        check(() -> ListNode.toList(s.mergeKLists(new ListNode[] {ListNode.of(7, 8, 9), ListNode.of(4, 5, 6), ListNode.of(1, 2, 3)})),
                list(1, 2, 3, 4, 5, 6, 7, 8, 9), "reverse order list by list");
        summary();
    }
}
