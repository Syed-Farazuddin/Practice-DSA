package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · Split Array Largest Sum · Hard
 * https://leetcode.com/problems/split-array-largest-sum/
 *
 * Split nums into k non-empty contiguous parts to minimise the largest part sum. Return that sum.
 *
 * Hint (only after 25 min stuck): The same as Capacity To Ship: binary search on the answer.
 */
public class SplitArrayLargestSum {

    public int splitArray(int[] nums, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new SplitArrayLargestSum();
        check(() -> s.splitArray(new int[] {7, 2, 5, 10, 8}, 2), 18, "[7,2,5] [10,8]");
        check(() -> s.splitArray(new int[] {1, 2, 3, 4, 5}, 2), 9, "[1,2,3] [4,5]");
        summary();
    }
}
