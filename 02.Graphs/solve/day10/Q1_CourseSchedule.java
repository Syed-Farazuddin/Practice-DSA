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
        summary();
    }
}
