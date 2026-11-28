package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · Expression Add Operators · Hard
 * https://leetcode.com/problems/expression-add-operators/
 *
 * Insert +, - or * between the digits of num so the expression equals target. Return all
 * expressions.
 *
 * Hint (only after 25 min stuck): Carry the running value and the last operand, so * can undo it:
 * value - last + last * cur. Use long.
 */
public class ExpressionAddOperators {

    public List<String> addOperators(String num, int target) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new ExpressionAddOperators();
        checkUnordered(() -> s.addOperators("123", 6), list("1*2*3", "1+2+3"), "123 → 6");
        checkUnordered(() -> s.addOperators("232", 8), list("2*3+2", "2+3*2"), "232 → 8");
        checkUnordered(() -> s.addOperators("3456237490", 9191), list(), "none");
        summary();
    }
}
