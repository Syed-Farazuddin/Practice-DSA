package solve.day21;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 21 · Q4 · Merge Intervals · Medium
 * https://leetcode.com/problems/merge-intervals/
 *
 * Merge all overlapping intervals.
 *
 * Hint (only after 25 min stuck): Sort by start; extend the last merged interval while the next
 * one starts before it ends.
 */
public class Q4_MergeIntervals {

    public int[][] merge(int[][] intervals) {
        // TODO
        return new int[0][];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_MergeIntervals();
        check(() -> s.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}), new int[][] {{1, 6}, {8, 10}, {15, 18}}, "example 1");
        check(() -> s.merge(new int[][] {{1, 4}, {4, 5}}), new int[][] {{1, 5}}, "touching intervals merge");
        summary();
    }
}
