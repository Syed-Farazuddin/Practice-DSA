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
            int[] a = {1, 2, 3};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 3, 2}, "[1,2,3]");
        check(() -> {
            int[] a = {3, 2, 1};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 2, 3}, "wraps around");
        check(() -> {
            int[] a = {1, 1, 5};
            s.nextPermutation(a);
            return a;
        }, new int[] {1, 5, 1}, "[1,1,5]");
        summary();
    }
}
