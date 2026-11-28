package solve.day23;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 23 · Q1 · Valid Parentheses · Easy
 * https://leetcode.com/problems/valid-parentheses/
 *
 * Is the string of ()[]{} brackets properly opened and closed?
 *
 * Hint (only after 25 min stuck): Push opening brackets; a closing bracket must match the top.
 */
public class Q1_ValidParentheses {

    public boolean isValid(String s) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_ValidParentheses();
        check(() -> s.isValid("()"), true, "()");
        check(() -> s.isValid("()[]{}"), true, "()[]{}");
        check(() -> s.isValid("(]"), false, "(]");
        check(() -> s.isValid("([])"), true, "([])");
        summary();
    }
}
