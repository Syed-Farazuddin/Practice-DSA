package solve.day24;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 24 · Q3 · Linked List Cycle II · Medium
 * https://leetcode.com/problems/linked-list-cycle-ii/
 *
 * Return the node where the cycle begins, or null if there is no cycle. O(1) memory.
 *
 * Hint (only after 25 min stuck): Floyd: slow/fast meet inside the cycle; then move one pointer to
 * head and step both by 1.
 */
public class Q3_LinkedListCycleII {

    public ListNode detectCycle(ListNode head) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_LinkedListCycleII();
        ListNode withCycle = ListNode.withCycle(1, 3, 2, 0, -4);
        check(() -> s.detectCycle(withCycle) == ListNode.nodeAt(withCycle, 1), true, "cycle starts at the node with 2");
        ListNode noCycle = ListNode.of(1);
        check(() -> s.detectCycle(noCycle) == null, true, "no cycle");
        summary();
    }
}
