package solve.day16;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 16 · Q1 · Matchsticks to Square · Medium
 * https://leetcode.com/problems/matchsticks-to-square/
 *
 * Can all matchsticks be used (each exactly once, unbroken) to form a square?
 *
 * Hint (only after 25 min stuck): 4 buckets of size total / 4. Sort descending so failures happen
 * early; skip buckets with the same fill.
 */
public class Q1_MatchsticksToSquare {

    public boolean makesquare(int[] matchsticks) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_MatchsticksToSquare();
        check(() -> s.makesquare(new int[] {1, 1, 2, 2, 2}), true, "side 2");
        check(() -> s.makesquare(new int[] {3, 3, 3, 3, 4}), false, "sum 16 but a 4 can't fit");
        summary();
    }
}
