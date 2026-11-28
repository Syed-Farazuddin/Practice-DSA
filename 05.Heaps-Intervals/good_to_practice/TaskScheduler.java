package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Task Scheduler · Medium
 * https://leetcode.com/problems/task-scheduler/
 *
 * Same tasks must be at least n intervals apart (idle slots allowed). Return the minimum
 * intervals.
 *
 * Hint (only after 25 min stuck): Formula from the most frequent task: max(tasks, (maxCount - 1) *
 * (n + 1) + countOfMax). Or simulate with a heap.
 */
public class TaskScheduler {

    public int leastInterval(char[] tasks, int n) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new TaskScheduler();
        check(() -> s.leastInterval("AAABBB".toCharArray(), 2), 8, "A B idle A B idle A B");
        check(() -> s.leastInterval("AAABBB".toCharArray(), 0), 6, "n = 0");
        check(() -> s.leastInterval("ACABDB".toCharArray(), 1), 6, "no idle needed");
        summary();
    }
}
