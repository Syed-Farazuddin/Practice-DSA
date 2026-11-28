package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q5 · Longest Consecutive Sequence · Medium
 * https://leetcode.com/problems/longest-consecutive-sequence/
 *
 * Return the length of the longest run of consecutive integers (in any order in the array), in
 * O(n).
 *
 * Hint (only after 25 min stuck): HashSet; only start counting from x when x - 1 is not in the
 * set.
 */
public class Q5_LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_LongestConsecutiveSequence();
        check(() -> s.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}), 4, "1,2,3,4");
        check(() -> s.longestConsecutive(new int[] {0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9, "0..8");
        check(() -> s.longestConsecutive(new int[] {1, 0, 1, 2}), 3, "duplicates");
        summary();
    }
}
