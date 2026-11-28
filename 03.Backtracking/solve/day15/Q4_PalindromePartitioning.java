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
        summary();
    }
}
