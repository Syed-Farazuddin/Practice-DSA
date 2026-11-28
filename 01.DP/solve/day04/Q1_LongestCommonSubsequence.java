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
        summary();
    }
}
