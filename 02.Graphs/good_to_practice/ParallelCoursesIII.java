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
 * Example 1:
 *   Input:  n = 3, relations = [[1,3],[2,3]], time = [3,2,5]
 *   Output: 8
 *   Why:    Courses 1 and 2 run together (3 months), then course 3 (5 months): 8.
 *
 * Constraints:
 *   - 1 <= n <= 5 * 10^4
 *   - 0 <= relations.length <= 5 * 10^4
 *   - 1 <= time[i] <= 10^4
 *   - the relations form a DAG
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
        check(() -> s.minimumTime(5, new int[][] {{1, 5}, {2, 5}, {3, 5}, {3, 4}, {4, 5}}, new int[] {1, 2, 3, 4, 5}),
                12, "example 2");
        check(() -> s.minimumTime(1, new int[][] {}, new int[] {7}), 7, "one course");
        check(() -> s.minimumTime(3, new int[][] {}, new int[] {4, 9, 2}), 9, "no relations: the longest course");
        check(() -> s.minimumTime(3, new int[][] {{1, 2}, {2, 3}}, new int[] {1, 1, 1}), 3, "chain: times add up");
        check(() -> s.minimumTime(4, new int[][] {{1, 2}, {1, 3}, {2, 4}, {3, 4}}, new int[] {1, 10, 2, 1}),
                12, "diamond: slower branch decides");
        check(() -> s.minimumTime(4, new int[][] {{1, 4}, {2, 4}, {3, 4}}, new int[] {5, 1, 1, 1}), 6, "one slow prerequisite");
        check(() -> s.minimumTime(6, new int[][] {{1, 2}, {2, 3}, {4, 5}, {5, 6}}, new int[] {1, 1, 1, 10, 10, 10}),
                30, "two independent chains");
        check(() -> s.minimumTime(9, new int[][] {{2, 7}, {2, 6}, {3, 6}, {4, 6}, {7, 6}, {2, 1}, {3, 1}, {4, 1}, {6, 1}, {7, 1}, {3, 8}, {5, 8}, {7, 8}, {1, 9}, {2, 9}, {6, 9}, {7, 9}}, new int[] {9, 5, 9, 5, 8, 7, 7, 8, 4}),
                32, "9 courses");
        check(() -> s.minimumTime(50000, chain(1, 50000), filled(50000, 10000)),
                500000000, "50000-course chain (answer 5·10^8 fits in int)");
        summary();
    }
}
