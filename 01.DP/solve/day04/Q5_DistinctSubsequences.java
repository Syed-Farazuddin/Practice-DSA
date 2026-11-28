package solve.day04;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 4 · Q5 · Distinct Subsequences · Hard
 * https://leetcode.com/problems/distinct-subsequences/
 *
 * Return the number of distinct subsequences of s that equal t.
 *
 * Example 1:
 *   Input:  s = "rabbbit", t = "rabbit"
 *   Output: 3
 *   Why:    Any one of the three b's can be dropped.
 *
 * Constraints:
 *   - 1 <= s.length, t.length <= 1000
 *   - the answer fits in a 32-bit int
 *
 * Hint (only after 25 min stuck): Match: f(i-1, j-1) + f(i-1, j). No match: f(i-1, j). Base: t
 * empty → 1.
 */
public class Q5_DistinctSubsequences {

    public int numDistinct(String s, String t) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_DistinctSubsequences();
        check(() -> s.numDistinct("rabbbit", "rabbit"), 3, "rabbbit / rabbit");
        check(() -> s.numDistinct("babgbag", "bag"), 5, "babgbag / bag");
        check(() -> s.numDistinct("a", "a"), 1, "single equal letter");
        check(() -> s.numDistinct("a", "b"), 0, "single different letter");
        check(() -> s.numDistinct("abc", "abc"), 1, "equal strings → 1");
        check(() -> s.numDistinct("ab", "abc"), 0, "t longer than s → 0");
        check(() -> s.numDistinct("aaa", "a"), 3, "pick any one of three a's");
        check(() -> s.numDistinct("aaaa", "aa"), 6, "C(4, 2) = 6");
        check(() -> s.numDistinct("abcabc", "abc"), 4, "abcabc / abc");
        check(() -> s.numDistinct("xyz", "zyx"), 0, "same letters, wrong order → 0");
        check(() -> s.numDistinct("aabdbaabeeadcbbdedacbbeecbabebaeeecaeabaedadcbdbcdaabebdadbbaeabdadeaabbabbecebbebcaddaacccebeaeedababedeacdeaaaeeaecbe", "bddabdcae"),
                10582116, "long string");
        summary();
    }
}
