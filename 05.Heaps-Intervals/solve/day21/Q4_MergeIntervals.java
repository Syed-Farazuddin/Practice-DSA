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
 * Example 1:
 *   Input:  intervals = [[1,3],[2,6],[8,10],[15,18]]
 *   Output: [[1,6],[8,10],[15,18]]
 *   Why:    [1,3] and [2,6] overlap → [1,6].
 *
 * Example 2:
 *   Input:  intervals = [[1,4],[4,5]]
 *   Output: [[1,5]]
 *   Why:    They share the point 4.
 *
 * Constraints:
 *   - 1 <= intervals.length <= 10^4
 *   - 0 <= start <= end <= 10^4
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
        check(() -> s.merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}}),
                new int[][] {{1, 6}, {8, 10}, {15, 18}}, "example 1");
        check(() -> s.merge(new int[][] {{1, 4}, {4, 5}}), new int[][] {{1, 5}}, "touching intervals merge");
        check(() -> s.merge(new int[][] {{1, 4}}), new int[][] {{1, 4}}, "one interval");
        check(() -> s.merge(new int[][] {{1, 4}, {0, 4}}), new int[][] {{0, 4}}, "unsorted input");
        check(() -> s.merge(new int[][] {{1, 4}, {2, 3}}), new int[][] {{1, 4}}, "one inside another");
        check(() -> s.merge(new int[][] {{1, 4}, {0, 0}}), new int[][] {{0, 0}, {1, 4}}, "zero-length interval before");
        check(() -> s.merge(new int[][] {{2, 2}, {2, 2}}), new int[][] {{2, 2}}, "identical points");
        check(() -> s.merge(new int[][] {{1, 2}, {3, 4}, {5, 6}}), new int[][] {{1, 2}, {3, 4}, {5, 6}}, "no overlaps");
        check(() -> s.merge(new int[][] {{5, 6}, {1, 2}, {3, 4}}), new int[][] {{1, 2}, {3, 4}, {5, 6}}, "no overlaps, unsorted");
        check(() -> s.merge(new int[][] {{1, 10}, {2, 3}, {4, 5}, {6, 7}, {8, 9}}),
                new int[][] {{1, 10}}, "one big interval swallows the rest");
        check(() -> s.merge(new int[][] {{2, 3}, {4, 5}, {6, 7}, {8, 9}, {1, 10}}),
                new int[][] {{1, 10}}, "the big one comes last");
        check(() -> s.merge(new int[][] {{1, 3}, {2, 4}, {3, 5}, {4, 6}}), new int[][] {{1, 6}}, "chain of overlaps");
        check(() -> s.merge(new int[][] {{0, 10000}, {10000, 10000}}), new int[][] {{0, 10000}}, "max values");
        summary();
    }
}
