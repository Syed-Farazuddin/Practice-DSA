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
        summary();
    }
}
