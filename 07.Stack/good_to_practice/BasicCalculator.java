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
        summary();
    }
}
