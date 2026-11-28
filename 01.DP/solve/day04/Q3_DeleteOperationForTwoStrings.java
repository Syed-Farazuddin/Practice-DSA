package solve.day04;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 4 · Q3 · Delete Operation for Two Strings · Medium
 * https://leetcode.com/problems/delete-operation-for-two-strings/
 *
 * Return the minimum number of deletions (from either string) to make the two strings equal.
 *
 * Example 1:
 *   Input:  word1 = "sea", word2 = "eat"
 *   Output: 2
 *   Why:    Delete "s" from sea and "t" from eat; both become "ea".
 *
 * Constraints:
 *   - 1 <= word1.length, word2.length <= 500
 *   - lowercase English letters only
 *
 * Hint (only after 25 min stuck): Keep the LCS, delete everything else: n + m - 2 * LCS.
 */
public class Q3_DeleteOperationForTwoStrings {

    public int minDistance(String word1, String word2) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_DeleteOperationForTwoStrings();
        check(() -> s.minDistance("sea", "eat"), 2, "sea / eat");
        check(() -> s.minDistance("leetcode", "etco"), 4, "leetcode / etco");
        check(() -> s.minDistance("a", "a"), 0, "already equal → 0");
        check(() -> s.minDistance("abc", "abc"), 0, "equal words → 0");
        check(() -> s.minDistance("a", "b"), 2, "nothing in common: delete everything");
        check(() -> s.minDistance("abc", "def"), 6, "3 + 3 deletions");
        check(() -> s.minDistance("a", "ab"), 1, "one is a prefix of the other");
        check(() -> s.minDistance("ab", "ba"), 2, "swapped letters");
        check(() -> s.minDistance("intention", "execution"), 8, "intention / execution");
        check(() -> s.minDistance("zzzz", "z"), 3, "repeated letters");
        check(() -> s.minDistance("abcdefghij".repeat(50), "jihgfedcba".repeat(50)), 802, "500 x 500 letters");
        summary();
    }
}
