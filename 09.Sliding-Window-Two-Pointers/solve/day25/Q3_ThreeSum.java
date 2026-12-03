package solve.day25;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 25 · Q3 · 3Sum · Medium
 * https://leetcode.com/problems/3sum/
 *
 * Return all unique triplets that sum to 0.
 *
 * Example 1:
 *   Input:  nums = [-1,0,1,2,-1,-4]
 *   Output: [[-1,-1,2],[-1,0,1]]
 *   Why:    [-1,0,1] appears twice by index but only once in the answer.
 *
 * Constraints:
 *   - 3 <= nums.length <= 3000
 *   - -10^5 <= nums[i] <= 10^5
 *
 * Hint (only after 25 min stuck): Sort; fix i, then Two Sum II on the rest. Skip equal values to
 * avoid duplicates.
 */
public class Q3_ThreeSum {

    public List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> list = new ArrayList<>();
        int target = 0;
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));


        for(int i = 0 ; i  < arr.length ; i++){
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            int first = arr[i];
            int ptr1 = i+1;
            int ptr2 = arr.length - 1;

            while(ptr1 < ptr2){
                int second = arr[ptr1];
                int third =arr[ptr2];
                int sum = first + second + third;

                if(sum == target){
                    List<Integer> ls = new ArrayList<Integer>();
                    ls.add(first);ls.add(second);ls.add(third);
                    list.add(ls);
                    ptr1++;ptr2--;

                    // Skip duplicate second elements
                    while (ptr1 < ptr2 && arr[ptr1] == arr[ptr1 - 1]) {
                        ptr1++;
                    }

                    // Skip duplicate third elements
                    while (ptr1 < ptr2 && arr[ptr2] == arr[ptr2 + 1]) {
                        ptr2--;
                    }

                }
                else if( sum < target){
                    ptr1++;
                }else {
                    ptr2--;
                }
            }
        }
        return list;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_ThreeSum();
        checkUnorderedDeep(() -> s.threeSum(new int[] {-1, 0, 1, 2, -1, -4}),
                lists(new int[][] {{-1, -1, 2}, {-1, 0, 1}}), "example 1");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 1, 1}), lists(new int[][] {}), "none");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 0, 0}), lists(new int[][] {{0, 0, 0}}), "zeros");
        checkUnorderedDeep(() -> s.threeSum(new int[] {0, 0, 0, 0}),
                lists(new int[][] {{0, 0, 0}}), "four zeros: still one triplet");
        checkUnorderedDeep(() -> s.threeSum(new int[] {1, 2, -3}), lists(new int[][] {{-3, 1, 2}}), "exactly three numbers");
        checkUnorderedDeep(() -> s.threeSum(new int[] {1, 2, 3}), lists(new int[][] {}), "all positive");
        checkUnorderedDeep(() -> s.threeSum(new int[] {-1, -2, -3}), lists(new int[][] {}), "all negative");
        checkUnorderedDeep(() -> s.threeSum(new int[] {-2, 0, 1, 1, 2}),
                lists(new int[][] {{-2, 0, 2}, {-2, 1, 1}}), "[-2,0,1,1,2]");
        checkUnorderedDeep(() -> s.threeSum(new int[] {-4, -2, -2, -2, 0, 1, 2, 2, 2, 3, 3, 4, 4, 6, 6}),
                lists(new int[][] {{-4, -2, 6}, {-4, 0, 4}, {-4, 1, 3}, {-4, 2, 2}, {-2, -2, 4}, {-2, 0, 2}}), "many duplicates");
        checkUnorderedDeep(() -> s.threeSum(new int[] {3, 0, -2, -1, 1, 2}),
                lists(new int[][] {{-2, -1, 3}, {-2, 0, 2}, {-1, 0, 1}}), "unsorted");
        checkUnorderedDeep(() -> s.threeSum(filled(3000, 0)),
                lists(new int[][] {{0, 0, 0}}), "3000 zeros → one triplet (watch for duplicates and O(n^3))");
        check(() -> s.threeSum(rand(3000, -100000, 100000, 21)).size(), 16335, "3000 random numbers");
        summary();
    }
}
