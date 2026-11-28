package solve.day04;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 4 · Q2 · Longest Palindromic Subsequence · Medium
 * https://leetcode.com/problems/longest-palindromic-subsequence/
 *
 * Return the length of the longest subsequence of s that is a palindrome.
 *
 * Hint (only after 25 min stuck): It is LCS(s, reverse(s)).
 */
public class Q2_LongestPalindromicSubsequence {

    public int longestPalindromeSubseq(String s) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_LongestPalindromicSubsequence();
        check(() -> s.longestPalindromeSubseq("bbbab"), 4, "bbbab");
        check(() -> s.longestPalindromeSubseq("cbbd"), 2, "cbbd");
        summary();
    }
}
