package solve.day15;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 15 · Q2 · Generate Parentheses · Medium
 * https://leetcode.com/problems/generate-parentheses/
 *
 * Return all well-formed strings of n pairs of parentheses.
 *
 * Example 1:
 *   Input:  n = 3
 *   Output: ["((()))","(()())","(())()","()(())","()()()"]
 *   Why:    The 5 balanced strings of 3 pairs.
 *
 * Constraints:
 *   - 1 <= n <= 8
 *
 * Hint (only after 25 min stuck): Add "(" while open < n; add ")" while close < open.
 */
public class Q2_GenerateParentheses {

    public List<String> generateParenthesis(int n) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_GenerateParentheses();
        checkUnordered(() -> s.generateParenthesis(3), list("((()))", "(()())", "(())()", "()(())", "()()()"), "n = 3");
        checkUnordered(() -> s.generateParenthesis(1), list("()"), "n = 1");
        checkUnordered(() -> s.generateParenthesis(2), list("(())", "()()"), "n = 2");
        checkUnordered(() -> s.generateParenthesis(4),
                list("(((())))", "((()()))", "((())())", "((()))()", "(()(()))", "(()()())", "(()())()", "(())(())", "(())()()", "()((()))", "()(()())", "()(())()", "()()(())", "()()()()"), "n = 4 → 14");
        check(() -> s.generateParenthesis(5).size(), 42, "n = 5 → 42 (Catalan)");
        check(() -> s.generateParenthesis(8).size(), 1430, "n = 8 → 1430");
        summary();
    }
}
