package solve.day10;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 10 · Q2 · Course Schedule II · Medium
 * https://leetcode.com/problems/course-schedule-ii/
 *
 * Same as Course Schedule, but return a valid order to take the courses, or an empty array if
 * impossible.
 *
 * Hint (only after 25 min stuck): Topological sort. The order Kahn pops nodes in is the answer.
 */
public class Q2_CourseScheduleII {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q2_CourseScheduleII();
        check(() -> s.findOrder(2, new int[][] {{1, 0}}), new int[] {0, 1}, "0 then 1");
        check(() -> validOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}},
                s.findOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}})), true, "any valid order of 4 courses");
        check(() -> s.findOrder(2, new int[][] {{1, 0}, {0, 1}}), new int[0], "cycle → empty");
        summary();
    }

    // ---------------------------------------------------------- helpers for the tests

    static boolean validOrder(int n, int[][] prerequisites, int[] order) {
        if (order == null || order.length != n) return false;
        int[] position = new int[n];
        Arrays.fill(position, -1);
        for (int i = 0; i < n; i++) {
            if (order[i] < 0 || order[i] >= n || position[order[i]] != -1) return false;
            position[order[i]] = i;
        }
        for (int[] p : prerequisites) if (position[p[1]] > position[p[0]]) return false;
        return true;
    }
}
