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
 * Example 1:
 *   Input:  s = "(]"
 *   Output: false
 *   Why:    The ( is closed by the wrong kind of bracket.
 *
 * Example 2:
 *   Input:  s = "([])"
 *   Output: true
 *   Why:    Properly nested.
 *
 * Constraints:
 *   - 1 <= s.length <= 10^4
 *   - s only has '()[]{}'
 *
 * Hint (only after 25 min stuck): Push opening brackets; a closing bracket must match the top.
 */
public class Q1_ValidParentheses {

    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }else {
                if(stack.isEmpty()) return false;
                char top = stack.pop();
                if((top == '(' && ch != ')') || (top == '{' && ch != '}') || (top == '[' && ch != ']')) return false;
            }
        }
        return stack.isEmpty();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_ValidParentheses();
        check(() -> s.isValid("()"), true, "()");
        check(() -> s.isValid("()[]{}"), true, "()[]{}");
        check(() -> s.isValid("(]"), false, "(]");
        check(() -> s.isValid("([])"), true, "([])");
        check(() -> s.isValid("("), false, "only an opener");
        check(() -> s.isValid(")"), false, "only a closer");
        check(() -> s.isValid("(("), false, "two openers");
        check(() -> s.isValid("))"), false, "two closers");
        check(() -> s.isValid("([)]"), false, "crossed brackets");
        check(() -> s.isValid("{[]}"), true, "{[]}");
        check(() -> s.isValid(")("), false, "closer before opener");
        check(() -> s.isValid("(((((())))))"), true, "deep nesting");
        check(() -> s.isValid("()))"), false, "extra closers at the end");
        check(() -> s.isValid("[({})]("), false, "valid prefix, dangling opener");
        check(() -> s.isValid("([{".repeat(3000)), false, "9000 openers, no closers");
        check(() -> s.isValid("(".repeat(5000) + ")".repeat(5000)), true, "10000 characters, valid");
        summary();
    }
}
