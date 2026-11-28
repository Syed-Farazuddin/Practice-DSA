package solve.day07;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 7 · Q4 · Wildcard Matching · Hard
 * https://leetcode.com/problems/wildcard-matching/
 *
 * Pattern p may contain '?' (any one character) and '*' (any sequence, including empty). Does p
 * match the whole of s?
 *
 * Example 1:
 *   Input:  s = "aa", p = "a"
 *   Output: false
 *   Why:    "a" matches only one character.
 *
 * Example 2:
 *   Input:  s = "aa", p = "*"
 *   Output: true
 *   Why:    '*' matches any sequence.
 *
 * Example 3:
 *   Input:  s = "cb", p = "?a"
 *   Output: false
 *   Why:    '?' matches c, but 'a' does not match b.
 *
 * Constraints:
 *   - 0 <= s.length, p.length <= 2000
 *   - s has lowercase letters; p has lowercase letters, '?' or '*'
 *
 * Hint (only after 25 min stuck): '*' either matches nothing f(i, j-1) or eats one more character
 * f(i-1, j).
 */
public class Q4_WildcardMatching {

    public boolean isMatch(String s, String p) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_WildcardMatching();
        check(() -> s.isMatch("aa", "a"), false, "aa / a");
        check(() -> s.isMatch("aa", "*"), true, "aa / *");
        check(() -> s.isMatch("cb", "?a"), false, "cb / ?a");
        check(() -> s.isMatch("adceb", "*a*b"), true, "adceb / *a*b");
        check(() -> s.isMatch("", ""), true, "both empty");
        check(() -> s.isMatch("", "*"), true, "empty s, pattern *");
        check(() -> s.isMatch("", "**"), true, "empty s, pattern **");
        check(() -> s.isMatch("", "?"), false, "empty s, pattern ? (needs one char)");
        check(() -> s.isMatch("a", ""), false, "empty pattern, non-empty s");
        check(() -> s.isMatch("abc", "abc"), true, "no wildcards, equal");
        check(() -> s.isMatch("abc", "a?c"), true, "? in the middle");
        check(() -> s.isMatch("acdcb", "a*c?b"), false, "acdcb / a*c?b");
        check(() -> s.isMatch("abcd", "*d"), true, "* at the start");
        check(() -> s.isMatch("abcd", "a*"), true, "* at the end");
        check(() -> s.isMatch("abefcdgiescdfimde", "ab*cd?i*de"), true, "several stars");
        check(() -> s.isMatch("mississippi", "m??*ss*?i*pi"), false, "mississippi");
        check(() -> s.isMatch("a".repeat(2000), "*".repeat(1000) + "b"),
                false, "2000 a's vs 1000 stars + b (needs DP, not backtracking)");
        summary();
    }
}
