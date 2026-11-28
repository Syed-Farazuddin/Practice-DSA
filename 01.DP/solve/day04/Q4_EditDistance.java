package solve.day04;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 4 · Q4 · Edit Distance · Medium
 * https://leetcode.com/problems/edit-distance/
 *
 * Return the minimum number of insert / delete / replace operations to turn word1 into word2.
 *
 * Example 1:
 *   Input:  word1 = "horse", word2 = "ros"
 *   Output: 3
 *   Why:    horse → rorse (replace h) → rose (delete r) → ros (delete e).
 *
 * Constraints:
 *   - 0 <= word1.length, word2.length <= 500
 *   - lowercase English letters only
 *
 * Hint (only after 25 min stuck): Match: f(i-1, j-1). Else 1 + min(insert f(i, j-1), delete f(i-1,
 * j), replace f(i-1, j-1)).
 */
public class Q4_EditDistance {

    public int minDistance(String word1, String word2) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_EditDistance();
        check(() -> s.minDistance("horse", "ros"), 3, "horse → ros");
        check(() -> s.minDistance("intention", "execution"), 5, "intention → execution");
        check(() -> s.minDistance("", "abc"), 3, "empty → abc: three inserts");
        check(() -> s.minDistance("abc", ""), 3, "abc → empty: three deletes");
        check(() -> s.minDistance("", ""), 0, "both empty → 0");
        check(() -> s.minDistance("same", "same"), 0, "equal words → 0");
        check(() -> s.minDistance("a", "b"), 1, "one replace");
        check(() -> s.minDistance("ab", "ba"), 2, "swap costs 2");
        check(() -> s.minDistance("kitten", "sitting"), 3, "kitten → sitting");
        check(() -> s.minDistance("sunday", "saturday"), 3, "sunday → saturday");
        check(() -> s.minDistance("abcdef", "azced"), 3, "abcdef → azced");
        check(() -> s.minDistance("zoologicoarchaeologist", "zoogeologist"), 10, "long words");
        check(() -> s.minDistance("a".repeat(500), "b".repeat(500)), 500, "500 x 500, nothing in common");
        summary();
    }
}
