package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Non-overlapping Intervals · Medium
 * https://leetcode.com/problems/non-overlapping-intervals/
 *
 * Return the minimum number of intervals to remove so the rest don't overlap.
 *
 * Hint (only after 25 min stuck): Greedy: sort by END, keep every interval that starts after the
 * last kept one ends.
 */
public class NonOverlappingIntervals {

    public int eraseOverlapIntervals(int[][] intervals) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new NonOverlappingIntervals();
        check(() -> s.eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 3}}), 1, "remove [1,3]");
        check(() -> s.eraseOverlapIntervals(new int[][] {{1, 2}, {1, 2}, {1, 2}}), 2, "three copies");
        check(() -> s.eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}}), 0, "touching is fine");
        summary();
    }
}
