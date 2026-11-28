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
 * Example 1:
 *   Input:  numCourses = 2, prerequisites = [[1,0]]
 *   Output: any valid order, e.g. [0,1]
 *   Why:    Course 1 needs course 0.
 *
 * Example 2:
 *   Input:  numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
 *   Output: any valid order, e.g. [0,1,2,3]
 *   Why:    [0,2,1,3] is also correct. Any order that respects the prerequisites passes.
 *
 * Example 3:
 *   Input:  numCourses = 2, prerequisites = [[1,0],[0,1]]
 *   Output: [] (impossible)
 *   Why:    0 and 1 need each other.
 *
 * Constraints:
 *   - 1 <= numCourses <= 2000
 *   - 0 <= prerequisites.length <= numCourses * (numCourses - 1)
 *   - all pairs are distinct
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
        check(() -> validOrder(2, new int[][] {{1, 0}}, s.findOrder(2, new int[][] {{1, 0}})), true, "0 then 1");
        check(() -> validOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}}, s.findOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}})),
                true, "any valid order of 4 courses");
        check(() -> s.findOrder(2, new int[][] {{1, 0}, {0, 1}}).length, 0, "cycle → empty array");
        check(() -> validOrder(1, new int[][] {}, s.findOrder(1, new int[][] {})), true, "one course");
        check(() -> validOrder(3, new int[][] {}, s.findOrder(3, new int[][] {})), true, "no prerequisites: any permutation");
        check(() -> validOrder(3, new int[][] {{0, 1}, {1, 2}}, s.findOrder(3, new int[][] {{0, 1}, {1, 2}})),
                true, "chain 2 → 1 → 0");
        check(() -> s.findOrder(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}).length, 0, "3-cycle → empty");
        check(() -> s.findOrder(3, new int[][] {{1, 0}, {1, 2}, {0, 1}}).length, 0, "cycle plus an extra edge → empty");
        check(() -> validOrder(6, new int[][] {{5, 4}, {4, 3}, {3, 2}, {2, 1}, {1, 0}}, s.findOrder(6, new int[][] {{5, 4}, {4, 3}, {3, 2}, {2, 1}, {1, 0}})),
                true, "long chain");
        check(() -> validOrder(5, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}, {4, 3}, {4, 0}}, s.findOrder(5, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}, {4, 3}, {4, 0}})),
                true, "layered DAG");
        check(() -> s.findOrder(4, new int[][] {{1, 0}, {3, 2}, {2, 3}}).length, 0, "one component has a cycle → empty");
        check(() -> validOrder(2000, chain(2000), s.findOrder(2000, chain(2000))), true, "2000-course chain");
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
