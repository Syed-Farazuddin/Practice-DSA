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
 * Example 1:
 *   Input:  s = "()())()"
 *   Output: ["(())()","()()()"]
 *   Why:    Removing one ) gives two different valid strings.
 *
 * Example 2:
 *   Input:  s = ")("
 *   Output: [""]
 *   Why:    Both have to go; the empty string is the only answer.
 *
 * Constraints:
 *   - 1 <= s.length <= 25
 *   - s has lowercase letters, '(' and ')'
 *   - at most 20 parentheses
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
        checkUnordered(() -> s.removeInvalidParentheses("()"), list("()"), "already valid");
        checkUnordered(() -> s.removeInvalidParentheses("n"), list("n"), "no parentheses");
        checkUnordered(() -> s.removeInvalidParentheses("x("), list("x"), "x(");
        checkUnordered(() -> s.removeInvalidParentheses("(("), list(""), "((");
        checkUnordered(() -> s.removeInvalidParentheses("(()"), list("()"), "(()");
        checkUnordered(() -> s.removeInvalidParentheses(")(f"), list("f"), ")(f");
        checkUnordered(() -> s.removeInvalidParentheses("())"), list("()"), "())");
        checkUnordered(() -> s.removeInvalidParentheses("((()"), list("()"), "((()");
        checkUnordered(() -> s.removeInvalidParentheses("(((k()(("), list("(k)", "k()"), "(((k()((");
        checkUnordered(() -> s.removeInvalidParentheses(")()("), list("()"), ")()(");
        checkUnordered(() -> s.removeInvalidParentheses("()((((((()l("), list("()()l"), "()((((((()l(");
        summary();
    }
}
