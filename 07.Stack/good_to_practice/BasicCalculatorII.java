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
 * Example 1:
 *   Input:  s = "3+2*2"
 *   Output: 7
 *   Why:    * before +: 3 + 4.
 *
 * Example 2:
 *   Input:  s = " 3/2 "
 *   Output: 1
 *   Why:    Integer division: 1.
 *
 * Constraints:
 *   - 1 <= s.length <= 3 * 10^5
 *   - s has digits, '+', '-', '*', '/' and spaces
 *   - the expression is valid; all intermediate results fit in int
 *   - integer division truncates toward zero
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
        check(() -> s.calculate("42"), 42, "single number");
        check(() -> s.calculate("0"), 0, "zero");
        check(() -> s.calculate("1-1"), 0, "1-1");
        check(() -> s.calculate("2*3*4"), 24, "only *");
        check(() -> s.calculate("100/10/3"), 3, "left to right division");
        check(() -> s.calculate("14-3/2"), 13, "14-3/2 → 13");
        check(() -> s.calculate("1+2*5/3+6/4*2"), 6, "mixed");
        check(() -> s.calculate("2147483647"), 2147483647, "Integer.MAX_VALUE");
        check(() -> s.calculate("1 - 2 - 3"), -4, "subtraction is left to right");
        check(() -> s.calculate("0/7"), 0, "zero divided");
        check(() -> s.calculate("   12   *   3  -  4 / 2 + 7  "), 41, "lots of spaces");
        check(() -> s.calculate("1+".repeat(100000) + "1"), 100001, "100001 ones");
        summary();
    }
}
