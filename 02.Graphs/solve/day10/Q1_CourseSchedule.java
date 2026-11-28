package solve.day10;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 10 · Q1 · Course Schedule · Medium
 * https://leetcode.com/problems/course-schedule/
 *
 * prerequisites[i] = [a, b] means you must take b before a. Can you finish all numCourses courses?
 *
 * Example 1:
 *   Input:  numCourses = 2, prerequisites = [[1,0]]
 *   Output: true
 *   Why:    Take course 0, then course 1.
 *
 * Example 2:
 *   Input:  numCourses = 2, prerequisites = [[1,0],[0,1]]
 *   Output: false
 *   Why:    0 needs 1 and 1 needs 0: impossible.
 *
 * Constraints:
 *   - 1 <= numCourses <= 2000
 *   - 0 <= prerequisites.length <= 5000
 *   - all pairs are distinct
 *
 * Hint (only after 25 min stuck): Is the directed graph acyclic? Kahn's algorithm: count how many
 * nodes you can pop.
 */
public class Q1_CourseSchedule {

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q1_CourseSchedule();
        check(() -> s.canFinish(2, new int[][] {{1, 0}}), true, "0 then 1");
        check(() -> s.canFinish(2, new int[][] {{1, 0}, {0, 1}}), false, "cycle");
        check(() -> s.canFinish(1, new int[][] {}), true, "one course, no prerequisites");
        check(() -> s.canFinish(5, new int[][] {}), true, "no prerequisites at all");
        check(() -> s.canFinish(3, new int[][] {{0, 1}, {0, 2}, {1, 2}}), true, "diamond-free DAG");
        check(() -> s.canFinish(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}), false, "3-cycle");
        check(() -> s.canFinish(4, new int[][] {{1, 0}, {2, 1}, {3, 2}, {1, 3}}), false, "cycle not involving course 0");
        check(() -> s.canFinish(5, new int[][] {{1, 4}, {2, 4}, {3, 1}, {3, 2}}), true, "two paths into course 3");
        check(() -> s.canFinish(4, new int[][] {{1, 0}, {0, 1}, {3, 2}}), false, "disconnected: one part has a cycle");
        check(() -> s.canFinish(6, new int[][] {{5, 4}, {4, 3}, {3, 2}, {2, 1}, {1, 0}}), true, "long chain");
        check(() -> s.canFinish(2000, chain(2000)), true, "2000-course chain (deep DFS)");
        summary();
    }
}
