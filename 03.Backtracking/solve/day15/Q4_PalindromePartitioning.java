package solve.day15;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 15 · Q4 · Palindrome Partitioning · Medium
 * https://leetcode.com/problems/palindrome-partitioning/
 *
 * Split s so that every piece is a palindrome. Return all possible splits.
 *
 * Example 1:
 *   Input:  s = "aab"
 *   Output: [["a","a","b"],["aa","b"]]
 *   Why:    "a"|"a"|"b" and "aa"|"b".
 *
 * Constraints:
 *   - 1 <= s.length <= 16
 *   - lowercase English letters only
 *
 * Hint (only after 25 min stuck): Try every end index for the first piece; recurse only when that
 * piece is a palindrome.
 */
public class Q4_PalindromePartitioning {

    public List<List<String>> partition(String s) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_PalindromePartitioning();
        checkUnordered(() -> s.partition("aab"), strLists(new String[][] {{"a", "a", "b"}, {"aa", "b"}}), "aab");
        checkUnordered(() -> s.partition("a"), strLists(new String[][] {{"a"}}), "a");
        checkUnordered(() -> s.partition("ab"), strLists(new String[][] {{"a", "b"}}), "ab");
        checkUnordered(() -> s.partition("aa"), strLists(new String[][] {{"a", "a"}, {"aa"}}), "aa");
        checkUnordered(() -> s.partition("aba"), strLists(new String[][] {{"a", "b", "a"}, {"aba"}}), "aba");
        checkUnordered(() -> s.partition("abba"),
                strLists(new String[][] {{"a", "b", "b", "a"}, {"a", "bb", "a"}, {"abba"}}), "abba");
        checkUnordered(() -> s.partition("abc"), strLists(new String[][] {{"a", "b", "c"}}), "only single letters");
        checkUnordered(() -> s.partition("efe"), strLists(new String[][] {{"e", "f", "e"}, {"efe"}}), "efe");
        checkUnordered(() -> s.partition("cbbbcc"),
                strLists(new String[][] {{"c", "b", "b", "b", "c", "c"}, {"c", "b", "b", "b", "cc"}, {"c", "b", "bb", "c", "c"}, {"c", "b", "bb", "cc"}, {"c", "bb", "b", "c", "c"}, {"c", "bb", "b", "cc"}, {"c", "bbb", "c", "c"}, {"c", "bbb", "cc"}, {"cbbbc", "c"}}), "cbbbcc");
        check(() -> s.partition("a".repeat(16)).size(), 32768, "16 a's → 2^15 = 32768 splits");
        summary();
    }
}
