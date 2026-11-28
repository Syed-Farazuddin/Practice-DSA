package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 1 · Next Greater Element I · Easy
 * https://leetcode.com/problems/next-greater-element-i/
 *
 * For each value in nums1 (a subset of nums2), find the first greater value to its right in nums2,
 * or -1.
 *
 * Example 1:
 *   Input:  nums1 = [4,1,2], nums2 = [1,3,4,2]
 *   Output: [-1,3,-1]
 *   Why:    Nothing greater follows 4 or 2 in nums2; 3 follows 1.
 *
 * Constraints:
 *   - 1 <= nums1.length <= nums2.length <= 1000
 *   - 0 <= values <= 10^4, all unique
 *   - nums1 is a subset of nums2
 *
 * Hint (only after 25 min stuck): Monotonic stack over nums2 filling a map value → next greater.
 */
public class NextGreaterElementI {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // TODO
        return new int[0];
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new NextGreaterElementI();
        check(() -> s.nextGreaterElement(new int[] {4, 1, 2}, new int[] {1, 3, 4, 2}), new int[] {-1, 3, -1}, "example 1");
        check(() -> s.nextGreaterElement(new int[] {2, 4}, new int[] {1, 2, 3, 4}), new int[] {3, -1}, "example 2");
        check(() -> s.nextGreaterElement(new int[] {1}, new int[] {1}), new int[] {-1}, "single element");
        check(() -> s.nextGreaterElement(new int[] {1}, new int[] {1, 2}), new int[] {2}, "next one is greater");
        check(() -> s.nextGreaterElement(new int[] {2}, new int[] {2, 1}), new int[] {-1}, "nothing greater after");
        check(() -> s.nextGreaterElement(new int[] {3, 1, 2}, new int[] {3, 1, 2}), new int[] {-1, 2, -1}, "same arrays");
        check(() -> s.nextGreaterElement(new int[] {1, 3, 5, 2, 4}, new int[] {6, 5, 4, 3, 2, 1, 7}),
                new int[] {7, 7, 7, 7, 7}, "the 7 at the end serves everyone");
        check(() -> s.nextGreaterElement(new int[] {5, 4, 3}, new int[] {1, 2, 3, 4, 5}),
                new int[] {-1, 5, 4}, "increasing nums2");
        check(() -> s.nextGreaterElement(new int[] {1, 2, 3}, new int[] {5, 4, 3, 2, 1}),
                new int[] {-1, -1, -1}, "decreasing nums2 → all -1");
        check(() -> s.nextGreaterElement(new int[] {137, 59, 92}, new int[] {124, 59, 81, 137, 92, 49, 101}),
                new int[] {-1, 81, 101}, "first greater, not the max");
        check(() -> Arrays.stream(s.nextGreaterElement(range(0, 1000), range(0, 1000))).sum(), 499499, "1000 increasing numbers");
        summary();
    }
}
