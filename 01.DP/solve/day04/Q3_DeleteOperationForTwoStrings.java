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
        summary();
    }
}
