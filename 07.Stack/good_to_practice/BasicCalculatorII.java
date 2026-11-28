package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · Basic Calculator II · Medium
 * https://leetcode.com/problems/basic-calculator-ii/
 *
 * Evaluate an expression with non-negative integers, + - * / and spaces (integer division).
 *
 * Hint (only after 25 min stuck): Push numbers with their sign; * and / apply immediately to the
 * top. Sum the stack at the end.
 */
public class BasicCalculatorII {

    public int calculate(String s) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new BasicCalculatorII();
        check(() -> s.calculate("3+2*2"), 7, "3+2*2");
        check(() -> s.calculate(" 3/2 "), 1, "3/2");
        check(() -> s.calculate(" 3+5 / 2 "), 5, "3+5/2");
        summary();
    }
}
