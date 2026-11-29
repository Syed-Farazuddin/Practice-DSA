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
 * Example 1:
 *   Input:  nums = [100,4,200,1,3,2]
 *   Output: 4
 *   Why:    1, 2, 3, 4 are all present.
 *
 * Constraints:
 *   - 0 <= nums.length <= 10^5
 *   - -10^9 <= nums[i] <= 10^9
 *
 * Hint (only after 25 min stuck): HashSet; only start counting from x when x - 1 is not in the
 * set.
 */
public class Q5_LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        // TODO

        if(nums.length == 0) return 0;
        int maxCount = 1;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num,0) + 1);
        }

        for(int num : nums){
            int latestNum = num;
            int currMax = 1;
            boolean checkNext = true;
            while(checkNext){
                if(map.containsKey(latestNum + 1)){
                    currMax++;
                    latestNum = latestNum + 1;
                }
                else checkNext = false;
            }
            maxCount = Math.max(currMax, maxCount);
        }
        return maxCount;
    }

    // Better approach 1: HashSet + count only from sequence starts. O(n) time, O(n) space.
    // Your version counts upward from every number, so a run of length L costs O(L²).
    // Here, x is a start only if x - 1 is missing, so each number is counted at most once.
    public int betterApproach1(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);                          // removes duplicates, O(1) lookups
        }

        int best = 0;
        for (int x : set) {
            if (set.contains(x - 1)) continue;     // not a start, the run's start will count it

            int len = 1;
            int cur = x;
            while (set.contains(cur + 1)) {        // walk up the run
                cur++;
                len++;
            }
            best = Math.max(best, len);
        }
        return best;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_LongestConsecutiveSequence();
        check(() -> s.longestConsecutive(new int[] {100, 4, 200, 1, 3, 2}), 4, "1,2,3,4");
        check(() -> s.longestConsecutive(new int[] {0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9, "0..8");
        check(() -> s.longestConsecutive(new int[] {1, 0, 1, 2}), 3, "duplicates");
        check(() -> s.longestConsecutive(new int[] {}), 0, "empty → 0");
        check(() -> s.longestConsecutive(new int[] {5}), 1, "one number");
        check(() -> s.longestConsecutive(new int[] {5, 5, 5}), 1, "all equal → 1");
        check(() -> s.longestConsecutive(new int[] {10, 30, 20}), 1, "no neighbours → 1");
        check(() -> s.longestConsecutive(new int[] {-1, -2, 0, 1}), 4, "negatives");
        check(() -> s.longestConsecutive(new int[] {-1000000000, 1000000000}), 1, "extreme values");
        check(() -> s.longestConsecutive(new int[] {9, 1, 4, 7, 3, -1, 0, 5, 8, -1, 6}), 7, "[9,1,4,7,3,-1,0,5,8,-1,6] → 7");
        check(() -> s.longestConsecutive(range(0, 100000)), 100000, "100000 consecutive (sorting is O(n log n); aim for O(n))");
        check(() -> s.longestConsecutive(java.util.stream.IntStream.range(0, 100000).map(i -> i * 2).toArray()),
                1, "100000 evens → 1");

        // betterApproach1 — same cases
        check(() -> s.betterApproach1(new int[] {100, 4, 200, 1, 3, 2}), 4, "[b1] 1,2,3,4");
        check(() -> s.betterApproach1(new int[] {0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9, "[b1] 0..8");
        check(() -> s.betterApproach1(new int[] {1, 0, 1, 2}), 3, "[b1] duplicates");
        check(() -> s.betterApproach1(new int[] {}), 0, "[b1] empty → 0");
        check(() -> s.betterApproach1(new int[] {5}), 1, "[b1] one number");
        check(() -> s.betterApproach1(new int[] {5, 5, 5}), 1, "[b1] all equal → 1");
        check(() -> s.betterApproach1(new int[] {10, 30, 20}), 1, "[b1] no neighbours → 1");
        check(() -> s.betterApproach1(new int[] {-1, -2, 0, 1}), 4, "[b1] negatives");
        check(() -> s.betterApproach1(new int[] {-1000000000, 1000000000}), 1, "[b1] extreme values");
        check(() -> s.betterApproach1(new int[] {9, 1, 4, 7, 3, -1, 0, 5, 8, -1, 6}), 7, "[b1] mixed → 7");
        check(() -> s.betterApproach1(range(0, 100000)), 100000, "[b1] 100000 consecutive");
        check(() -> s.betterApproach1(java.util.stream.IntStream.range(0, 100000).map(i -> i * 2).toArray()),
                1, "[b1] 100000 evens → 1");
        summary();
    }
}
