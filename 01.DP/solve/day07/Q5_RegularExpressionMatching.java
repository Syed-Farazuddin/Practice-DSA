package solve.day07;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 7 · Q5 · Regular Expression Matching · Hard
 * https://leetcode.com/problems/regular-expression-matching/
 *
 * Pattern p may contain '.' (any one character) and 'x*' (zero or more of the previous character).
 * Does p match the whole of s?
 *
 * Hint (only after 25 min stuck): When p[j+1] == '*': skip 'x*' entirely, or (if the first chars
 * match) use it once and stay on j.
 */
public class Q5_RegularExpressionMatching {

    public boolean isMatch(String s, String p) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_RegularExpressionMatching();
        check(() -> s.isMatch("aa", "a"), false, "aa / a");
        check(() -> s.isMatch("aa", "a*"), true, "aa / a*");
        check(() -> s.isMatch("ab", ".*"), true, "ab / .*");
        check(() -> s.isMatch("aab", "c*a*b"), true, "aab / c*a*b");
        check(() -> s.isMatch("mississippi", "mis*is*p*."), false, "mississippi");
        summary();
    }
}
