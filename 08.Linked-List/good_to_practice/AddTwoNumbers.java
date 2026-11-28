package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Add Two Numbers · Medium
 * https://leetcode.com/problems/add-two-numbers/
 *
 * Each list stores a number's digits in reverse order. Return their sum as a list in the same
 * format.
 *
 * Hint (only after 25 min stuck): Walk both lists with a carry; keep going while either list or
 * the carry remains.
 */
public class AddTwoNumbers {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // TODO
        return null;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new AddTwoNumbers();
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(2, 4, 3), ListNode.of(5, 6, 4))), list(7, 0, 8), "342 + 465");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(0), ListNode.of(0))), list(0), "0 + 0");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(9, 9, 9, 9, 9, 9, 9), ListNode.of(9, 9, 9, 9))),
                list(8, 9, 9, 9, 0, 0, 0, 1), "carry at the end");
        summary();
    }
}
