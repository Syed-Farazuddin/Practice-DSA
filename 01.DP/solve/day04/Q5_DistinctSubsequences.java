package solve.day04;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 4 · Q5 · Distinct Subsequences · Hard
 * https://leetcode.com/problems/distinct-subsequences/
 *
 * Return the number of distinct subsequences of s that equal t.
 *
 * Hint (only after 25 min stuck): Match: f(i-1, j-1) + f(i-1, j). No match: f(i-1, j). Base: t
 * empty → 1.
 */
public class Q5_DistinctSubsequences {

    public int numDistinct(String s, String t) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_DistinctSubsequences();
        check(() -> s.numDistinct("rabbbit", "rabbit"), 3, "rabbbit / rabbit");
        check(() -> s.numDistinct("babgbag", "bag"), 5, "babgbag / bag");
        summary();
    }
}
