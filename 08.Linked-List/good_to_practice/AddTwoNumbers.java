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
 * Example 1:
 *   Input:  l1 = [2,4,3], l2 = [5,6,4]
 *   Output: [7,0,8]
 *   Why:    342 + 465 = 807, stored reversed.
 *
 * Constraints:
 *   - 1 <= number of nodes in each list <= 100
 *   - 0 <= Node.val <= 9
 *   - no leading zeros except the number 0 itself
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
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(5), ListNode.of(5))),
                list(0, 1), "5 + 5: new digit from the carry");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(1), ListNode.of(9, 9, 9))),
                list(0, 0, 0, 1), "short + long with carries");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(9, 9, 9), ListNode.of(1))),
                list(0, 0, 0, 1), "long + short with carries");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(1, 8), ListNode.of(0))), list(1, 8), "plus zero");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(2, 4, 9), ListNode.of(5, 6, 4, 9))),
                list(7, 0, 4, 0, 1), "different lengths");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1), ListNode.of(5, 6, 4))),
                list(6, 6, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1), "100-digit number (overflows long: do it digit by digit)");
        check(() -> ListNode.toList(s.addTwoNumbers(ListNode.of(9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9), ListNode.of(1))),
                list(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1), "100 nines + 1 → 101 digits");
        summary();
    }
}
