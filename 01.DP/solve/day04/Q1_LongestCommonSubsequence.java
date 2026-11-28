package solve.day04;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 4 · Q1 · Longest Common Subsequence · Medium
 * https://leetcode.com/problems/longest-common-subsequence/
 *
 * Return the length of the longest subsequence common to both strings.
 *
 * Example 1:
 *   Input:  text1 = "abcde", text2 = "ace"
 *   Output: 3
 *   Why:    "ace" appears in both, in order.
 *
 * Example 2:
 *   Input:  text1 = "abc", text2 = "def"
 *   Output: 0
 *   Why:    No letter in common.
 *
 * Constraints:
 *   - 1 <= text1.length, text2.length <= 1000
 *   - lowercase English letters only
 *
 * Hint (only after 25 min stuck): Match: 1 + f(i-1, j-1). No match: max(f(i-1, j), f(i, j-1)).
 */
public class Q1_LongestCommonSubsequence {

    public int longestCommonSubsequence(String text1, String text2) {
        // TODO: recursion → memo → tabulation → two rows
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_LongestCommonSubsequence();
        check(() -> s.longestCommonSubsequence("abcde", "ace"), 3, "abcde / ace");
        check(() -> s.longestCommonSubsequence("abc", "abc"), 3, "abc / abc");
        check(() -> s.longestCommonSubsequence("abc", "def"), 0, "abc / def");
        check(() -> s.longestCommonSubsequence("a", "a"), 1, "single equal letters");
        check(() -> s.longestCommonSubsequence("a", "b"), 0, "single different letters");
        check(() -> s.longestCommonSubsequence("abc", "cba"), 1, "reversed: only one letter can line up");
        check(() -> s.longestCommonSubsequence("aaaa", "aa"), 2, "repeated letters");
        check(() -> s.longestCommonSubsequence("bl", "yby"), 1, "bl / yby");
        check(() -> s.longestCommonSubsequence("oxcpqrsvwf", "shmtulqrypy"), 2, "oxcpqrsvwf / shmtulqrypy → qr");
        check(() -> s.longestCommonSubsequence("ezupkr", "ubmrapg"), 2, "ezupkr / ubmrapg");
        check(() -> s.longestCommonSubsequence("abcdefgh", "axbxcxdxexfxgxh"), 8, "one string inside the other with gaps");
        check(() -> s.longestCommonSubsequence("ab".repeat(500), "ba".repeat(500)), 999, "1000 x 1000 letters (needs O(n·m) DP)");
        summary();
    }
}
