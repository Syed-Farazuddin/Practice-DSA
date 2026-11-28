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
        summary();
    }
}
