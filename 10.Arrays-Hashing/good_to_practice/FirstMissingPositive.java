package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 5 · First Missing Positive · Hard
 * https://leetcode.com/problems/first-missing-positive/
 *
 * Return the smallest positive integer missing from nums, in O(n) time and O(1) extra space.
 *
 * Hint (only after 25 min stuck): Cyclic sort: put each value v in 1..n at index v - 1. The first
 * index i with nums[i] != i + 1 gives the answer.
 */
public class FirstMissingPositive {

    public int firstMissingPositive(int[] nums) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new FirstMissingPositive();
        check(() -> s.firstMissingPositive(new int[] {1, 2, 0}), 3, "example 1");
        check(() -> s.firstMissingPositive(new int[] {3, 4, -1, 1}), 2, "example 2");
        check(() -> s.firstMissingPositive(new int[] {7, 8, 9, 11, 12}), 1, "example 3");
        summary();
    }
}
