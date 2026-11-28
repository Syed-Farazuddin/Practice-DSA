package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Insert Interval · Medium
 * https://leetcode.com/problems/insert-interval/
 *
 * intervals is sorted and non-overlapping. Insert newInterval, merging where needed.
 *
 * Hint (only after 25 min stuck): Three phases: copy intervals that end before it, merge the
 * overlapping ones, copy the rest.
 */
public class InsertInterval {

    public int[][] insert(int[][] intervals, int[] newInterval) {
        // TODO
        return new int[0][];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new InsertInterval();
        check(() -> s.insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5}), new int[][] {{1, 5}, {6, 9}}, "example 1");
        check(() -> s.insert(new int[][] {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[] {4, 8}),
                new int[][] {{1, 2}, {3, 10}, {12, 16}}, "example 2");
        summary();
    }
}
