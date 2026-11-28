package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 4 · Next Permutation · Medium
 * https://leetcode.com/problems/next-permutation/
 *
 * Rearrange nums into the next lexicographically greater permutation (or the smallest one if
 * none). In place.
 *
 * Example 1:
 *   Input:  nums = [1,2,3]
 *   Output: [1,3,2]
 *   Why:    The next arrangement after 123 is 132.
 *
 * Example 2:
 *   Input:  nums = [3,2,1]
 *   Output: [1,2,3]
 *   Why:    Already the largest, so wrap around to the smallest.
 *
 * Constraints:
 *   - 1 <= nums.length <= 100
 *   - 0 <= nums[i] <= 100
 *
 * Hint (only after 25 min stuck): From the right, find the first i with a[i] < a[i+1]; swap with
 * the next larger value to its right; reverse the suffix.
 */
public class NextPermutation {

    public void nextPermutation(int[] nums) {
        // TODO
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new NextPermutation();
        check(() -> {
            int[] a = new int[] {1, 2, 3};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 3, 2}, "[1,2,3]");
        check(() -> {
            int[] a = new int[] {3, 2, 1};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 2, 3}, "[3,2,1]");
        check(() -> {
            int[] a = new int[] {1, 1, 5};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 5, 1}, "[1,1,5]");
        check(() -> {
            int[] a = new int[] {1};
            s.nextPermutation(a);
            return a;
        }, new int[] {1}, "[1]");
        check(() -> {
            int[] a = new int[] {1, 2};
            s.nextPermutation(a);
            return a;
        }, new int[] {2, 1}, "[1,2]");
        check(() -> {
            int[] a = new int[] {2, 1};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 2}, "[2,1]");
        check(() -> {
            int[] a = new int[] {1, 3, 2};
            s.nextPermutation(a);
            return a;
        }, new int[] {2, 1, 3}, "[1,3,2]");
        check(() -> {
            int[] a = new int[] {2, 3, 1};
            s.nextPermutation(a);
            return a;
        }, new int[] {3, 1, 2}, "[2,3,1]");
        check(() -> {
            int[] a = new int[] {1, 5, 1};
            s.nextPermutation(a);
            return a;
        }, new int[] {5, 1, 1}, "[1,5,1] (duplicates)");
        check(() -> {
            int[] a = new int[] {5, 1, 1};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 1, 5}, "[5,1,1] → wraps to [1,1,5]");
        check(() -> {
            int[] a = new int[] {2, 2, 2};
            s.nextPermutation(a);
            return a;
        }, new int[] {2, 2, 2}, "all equal");
        check(() -> {
            int[] a = new int[] {1, 2, 4, 3, 2, 1};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 3, 1, 2, 2, 4}, "swap then reverse the suffix");
        check(() -> {
            int[] a = new int[] {4, 2, 0, 2, 3, 2, 0};
            s.nextPermutation(a);
            return a;
        }, new int[] {4, 2, 0, 3, 0, 2, 2}, "[4,2,0,2,3,2,0]");
        summary();
    }
}
