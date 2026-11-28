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
 * Example 1:
 *   Input:  s = "bbbab"
 *   Output: 4
 *   Why:    "bbbb" is a palindromic subsequence.
 *
 * Example 2:
 *   Input:  s = "cbbd"
 *   Output: 2
 *   Why:    "bb".
 *
 * Constraints:
 *   - 1 <= s.length <= 1000
 *   - lowercase English letters only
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
        check(() -> s.longestPalindromeSubseq("a"), 1, "one letter");
        check(() -> s.longestPalindromeSubseq("ab"), 1, "two different letters");
        check(() -> s.longestPalindromeSubseq("aa"), 2, "two equal letters");
        check(() -> s.longestPalindromeSubseq("abcde"), 1, "no repeats: any single letter");
        check(() -> s.longestPalindromeSubseq("racecar"), 7, "already a palindrome");
        check(() -> s.longestPalindromeSubseq("agbdba"), 5, "agbdba → abdba");
        check(() -> s.longestPalindromeSubseq("character"), 5, "character → carac");
        check(() -> s.longestPalindromeSubseq("aaaaaaaaaa"), 10, "all the same letter");
        check(() -> s.longestPalindromeSubseq("euazbipzncptldueeuechubrcourfpftcebikrxhybkymimgvldiwqvkszfycvqyvtiwfckexmowcxztkfyzqovbtmzpxojfofbvwnncajvrvdbvjhcrameamcfmcoxryjukhpljwszknhiypvyskmsujkuggpztltpgoczafmfelahqwjbhxtjmebnymdyxoeodqmvkxittxjnlltmoobsgzdfhismogqfpfhvqnxeuosjqqalvwhsidgiavcatjjgeztrjuoixxxoznklcxolgpuktirmduxdywwlbikaqkqajzbsjvdgjcnbtfksqhquiwnwflkldgdrqrnwmshdpykicozfowmumzeuznolmgjlltypyufpzjpuvucmesnnrwppheizkapovoloneaxpfinaontwtdqsdvzmqlgkdxlbeguackbdkftzbnynmcejtwudocemcfnuzbttcoew"),
                159, "1000-ish letters (needs O(n^2) DP)");
        summary();
    }
}
