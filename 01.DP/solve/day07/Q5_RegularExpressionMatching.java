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
 * Example 1:
 *   Input:  s = "aa", p = "a"
 *   Output: false
 *   Why:    "a" matches one character, not two.
 *
 * Example 2:
 *   Input:  s = "aa", p = "a*"
 *   Output: true
 *   Why:    'a*' means zero or more a's.
 *
 * Example 3:
 *   Input:  s = "ab", p = ".*"
 *   Output: true
 *   Why:    '.*' means zero or more of any character.
 *
 * Constraints:
 *   - 1 <= s.length <= 20
 *   - 1 <= p.length <= 20
 *   - s has lowercase letters; p has lowercase letters, '.' or '*'
 *   - every '*' has a valid character before it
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
        check(() -> s.isMatch("a", "a"), true, "single equal char");
        check(() -> s.isMatch("a", "."), true, "dot matches one char");
        check(() -> s.isMatch("a", "ab*"), true, "b* matches zero b's");
        check(() -> s.isMatch("ab", ".*c"), false, ".*c needs a trailing c");
        check(() -> s.isMatch("aaa", "a*a"), true, "star then the same letter");
        check(() -> s.isMatch("aaa", "ab*a*c*a"), true, "aaa / ab*a*c*a");
        check(() -> s.isMatch("aaa", "aaaa"), false, "pattern longer than s");
        check(() -> s.isMatch("mississippi", "mis*is*ip*."), true, "mississippi, matching pattern");
        check(() -> s.isMatch("a", ".*..a*"), false, "needs two chars, only one available");
        check(() -> s.isMatch("bbbba", ".*a*a"), true, "bbbba / .*a*a");
        check(() -> s.isMatch("aaaaaaaaaaaaaaaaaaab", "a*a*a*a*a*a*a*a*a*c"),
                false, "many stars, no match (backtracking blows up without memo)");
        summary();
    }
}
