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
 * Example 1:
 *   Input:  intervals = [[1,3],[6,9]], newInterval = [2,5]
 *   Output: [[1,5],[6,9]]
 *   Why:    [2,5] overlaps [1,3] → [1,5].
 *
 * Example 2:
 *   Input:  intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
 *   Output: [[1,2],[3,10],[12,16]]
 *   Why:    [4,8] overlaps [3,5], [6,7] and [8,10].
 *
 * Constraints:
 *   - 0 <= intervals.length <= 10^4
 *   - intervals is sorted by start and non-overlapping
 *   - 0 <= start <= end <= 10^5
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
        check(() -> s.insert(new int[][] {}, new int[] {5, 7}), new int[][] {{5, 7}}, "empty list");
        check(() -> s.insert(new int[][] {{1, 5}}, new int[] {2, 3}),
                new int[][] {{1, 5}}, "new interval inside an existing one");
        check(() -> s.insert(new int[][] {{1, 5}}, new int[] {0, 6}), new int[][] {{0, 6}}, "new interval covers everything");
        check(() -> s.insert(new int[][] {{3, 5}}, new int[] {1, 2}), new int[][] {{1, 2}, {3, 5}}, "goes before everything");
        check(() -> s.insert(new int[][] {{1, 2}}, new int[] {3, 4}), new int[][] {{1, 2}, {3, 4}}, "goes after everything");
        check(() -> s.insert(new int[][] {{1, 2}, {5, 6}}, new int[] {3, 4}),
                new int[][] {{1, 2}, {3, 4}, {5, 6}}, "fits in a gap");
        check(() -> s.insert(new int[][] {{1, 2}, {5, 6}}, new int[] {2, 5}), new int[][] {{1, 6}}, "touches both neighbours");
        check(() -> s.insert(new int[][] {{1, 5}}, new int[] {5, 7}), new int[][] {{1, 7}}, "touches the end");
        check(() -> s.insert(new int[][] {{1, 5}}, new int[] {6, 8}),
                new int[][] {{1, 5}, {6, 8}}, "just after (6 does not touch 5)");
        check(() -> s.insert(new int[][] {{0, 0}, {2, 2}}, new int[] {1, 1}),
                new int[][] {{0, 0}, {1, 1}, {2, 2}}, "zero-length intervals");
        summary();
    }
}
