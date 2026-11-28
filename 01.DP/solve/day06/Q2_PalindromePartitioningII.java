package solve.day06;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 6 · Q2 · Palindrome Partitioning II · Hard
 * https://leetcode.com/problems/palindrome-partitioning-ii/
 *
 * Return the minimum number of cuts so that every piece of s is a palindrome.
 *
 * Example 1:
 *   Input:  s = "aab"
 *   Output: 1
 *   Why:    "aa" | "b" needs 1 cut.
 *
 * Constraints:
 *   - 1 <= s.length <= 2000
 *   - lowercase English letters only
 *
 * Hint (only after 25 min stuck): Front partition: f(i) = min over j >= i where s[i..j] is a
 * palindrome of 1 + f(j+1). Answer is f(0) - 1.
 */
public class Q2_PalindromePartitioningII {

    public int minCut(String s) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_PalindromePartitioningII();
        check(() -> s.minCut("aab"), 1, "aa | b");
        check(() -> s.minCut("a"), 0, "a");
        check(() -> s.minCut("ab"), 1, "a | b");
        check(() -> s.minCut("aa"), 0, "already a palindrome → 0");
        check(() -> s.minCut("racecar"), 0, "racecar → 0");
        check(() -> s.minCut("abc"), 2, "no palindromes longer than 1 → n - 1");
        check(() -> s.minCut("abba"), 0, "even palindrome → 0");
        check(() -> s.minCut("abccbc"), 2, "a | bccb | c → 2");
        check(() -> s.minCut("banana"), 1, "b | anana → 1");
        check(() -> s.minCut("aabaa"), 0, "whole string → 0");
        check(() -> s.minCut("cabababcbc"), 3, "cabababcbc → 3");
        check(() -> s.minCut("ababbbabbababa"), 3, "ababbbabbababa → 3");
        check(() -> s.minCut("ab".repeat(1000)), 1, "2000 letters 'abab...' (needs O(n^2))");
        summary();
    }
}
