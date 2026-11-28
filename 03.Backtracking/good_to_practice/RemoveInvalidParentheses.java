package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 6 · Remove Invalid Parentheses · Hard
 * https://leetcode.com/problems/remove-invalid-parentheses/
 *
 * Remove the minimum number of parentheses to make s valid. Return all unique results.
 *
 * Hint (only after 25 min stuck): Count the extra ( and ) first, then backtrack removing exactly
 * that many, skipping duplicate removals.
 */
public class RemoveInvalidParentheses {

    public List<String> removeInvalidParentheses(String s) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new RemoveInvalidParentheses();
        checkUnordered(() -> s.removeInvalidParentheses("()())()"), list("(())()", "()()()"), "()())()");
        checkUnordered(() -> s.removeInvalidParentheses("(a)())()"), list("(a())()", "(a)()()"), "(a)())()");
        checkUnordered(() -> s.removeInvalidParentheses(")("), list(""), ")(");
        summary();
    }
}
