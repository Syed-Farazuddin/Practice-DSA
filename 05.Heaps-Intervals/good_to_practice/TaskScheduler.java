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
 * Example 1:
 *   Input:  tasks = ["A","A","A","B","B","B"], n = 2
 *   Output: 8
 *   Why:    A B idle A B idle A B: 8 slots.
 *
 * Example 2:
 *   Input:  tasks = ["A","A","A","B","B","B"], n = 0
 *   Output: 6
 *   Why:    No cooldown: just run all 6.
 *
 * Constraints:
 *   - 1 <= tasks.length <= 10^4
 *   - tasks are uppercase letters
 *   - 0 <= n <= 100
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
        check(() -> s.leastInterval("A".toCharArray(), 0), 1, "one task");
        check(() -> s.leastInterval("A".toCharArray(), 100), 1, "one task, long cooldown");
        check(() -> s.leastInterval("AAA".toCharArray(), 2), 7, "same task three times: A _ _ A _ _ A");
        check(() -> s.leastInterval("AAAA".toCharArray(), 0), 4, "n = 0, same task");
        check(() -> s.leastInterval("AAABBBCCC".toCharArray(), 2), 9, "three groups fill the gaps");
        check(() -> s.leastInterval("AAAAAABCDEFG".toCharArray(), 2), 16, "one dominant task");
        check(() -> s.leastInterval("ABCDEFG".toCharArray(), 3), 7, "all different → no idle");
        check(() -> s.leastInterval("AABBCCDDEEFF".toCharArray(), 1), 12, "pairs, n = 1");
        check(() -> s.leastInterval("AAABBBCCD".toCharArray(), 2), 9, "more types than slots: no idle");
        check(() -> s.leastInterval("A".repeat(5000).toCharArray(), 100), 504900, "5000 A, n = 100");
        summary();
    }
}
