package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 7 · Basic Calculator · Hard
 * https://leetcode.com/problems/basic-calculator/
 *
 * Evaluate an expression with +, -, parentheses, spaces and unary minus.
 *
 * Example 1:
 *   Input:  s = "(1+(4+5+2)-3)+(6+8)"
 *   Output: 23
 *   Why:    (1 + 11 - 3) + 14 = 23.
 *
 * Constraints:
 *   - 1 <= s.length <= 3 * 10^5
 *   - s has digits, '+', '-', '(', ')' and spaces
 *   - '-' can be unary ('-1', '-(2 + 3)'); '+' is never unary
 *   - the result fits in int
 *
 * Hint (only after 25 min stuck): Keep result and sign; on "(" push them and reset; on ")" pop and
 * combine.
 */
public class BasicCalculator {

    public int calculate(String s) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new BasicCalculator();
        check(() -> s.calculate("1 + 1"), 2, "1 + 1");
        check(() -> s.calculate(" 2-1 + 2 "), 3, "2-1+2");
        check(() -> s.calculate("(1+(4+5+2)-3)+(6+8)"), 23, "nested");
        check(() -> s.calculate("7"), 7, "single number");
        check(() -> s.calculate("-1"), -1, "unary minus");
        check(() -> s.calculate("-(2 + 3)"), -5, "unary minus before parentheses");
        check(() -> s.calculate("1-(-2)"), 3, "minus a negative");
        check(() -> s.calculate("- (3 + (4 + 5))"), -12, "unary minus, nested");
        check(() -> s.calculate("(((5)))"), 5, "redundant parentheses");
        check(() -> s.calculate("10 - (2 - (3 - 4))"), 7, "alternating signs through nesting");
        check(() -> s.calculate("2147483647"), 2147483647, "Integer.MAX_VALUE");
        check(() -> s.calculate("1 - (     -2)"), 3, "spaces inside");
        check(() -> s.calculate("(12)-(-(3))"), 15, "(12)-(-(3)) → 15");
        check(() -> s.calculate("(".repeat(10000) + "1" + ")".repeat(10000)),
                1, "10000 levels of nesting (recursive parsers may overflow)");
        summary();
    }
}
