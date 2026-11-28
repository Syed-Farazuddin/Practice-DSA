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
        check(() -> s.minDistance("", "abc"), 3, "empty → abc");
        summary();
    }
}
