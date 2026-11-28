package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · Parallel Courses III · Hard
 * https://leetcode.com/problems/parallel-courses-iii/
 *
 * Courses 1..n, relations[i] = [prev, next], course i takes time[i-1] months, and any number can
 * run at once. Return the minimum months to finish all courses.
 *
 * Hint (only after 25 min stuck): Longest path in a DAG: topological order, finish[v] = time[v] +
 * max(finish of prerequisites).
 */
public class ParallelCoursesIII {

    public int minimumTime(int n, int[][] relations, int[] time) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new ParallelCoursesIII();
        check(() -> s.minimumTime(3, new int[][] {{1, 3}, {2, 3}}, new int[] {3, 2, 5}), 8, "example 1");
        check(() -> s.minimumTime(5, new int[][] {{1, 5}, {2, 5}, {3, 5}, {3, 4}, {4, 5}}, new int[] {1, 2, 3, 4, 5}), 12, "example 2");
        summary();
    }
}
