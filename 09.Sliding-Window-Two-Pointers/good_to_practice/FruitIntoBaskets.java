package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Fruit Into Baskets · Medium
 * https://leetcode.com/problems/fruit-into-baskets/
 *
 * Return the length of the longest subarray containing at most 2 distinct values.
 *
 * Example 1:
 *   Input:  fruits = [1,2,1]
 *   Output: 3
 *   Why:    All three trees hold only types 1 and 2.
 *
 * Constraints:
 *   - 1 <= fruits.length <= 10^5
 *   - 0 <= fruits[i] < fruits.length
 *
 * Hint (only after 25 min stuck): Variable window with a count map; shrink while the map has more
 * than 2 keys.
 */
public class FruitIntoBaskets {

    public int totalFruit(int[] fruits) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new FruitIntoBaskets();
        check(() -> s.totalFruit(new int[] {1, 2, 1}), 3, "example 1");
        check(() -> s.totalFruit(new int[] {0, 1, 2, 2}), 3, "example 2");
        check(() -> s.totalFruit(new int[] {1, 2, 3, 2, 2}), 4, "example 3");
        check(() -> s.totalFruit(new int[] {0}), 1, "one tree");
        check(() -> s.totalFruit(new int[] {0, 0, 0, 0}), 4, "one type");
        check(() -> s.totalFruit(new int[] {0, 1, 0, 1, 0, 1}), 6, "two types alternating");
        check(() -> s.totalFruit(new int[] {0, 1, 2, 3, 4, 5}), 2, "all different → 2");
        check(() -> s.totalFruit(new int[] {3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4}), 5, "[3,3,3,1,2,1,1,2,3,3,4] → 5");
        check(() -> s.totalFruit(new int[] {1, 0, 1, 4, 1, 4, 1, 2, 3}), 5, "[1,0,1,4,1,4,1,2,3] → 5");
        check(() -> s.totalFruit(java.util.stream.IntStream.range(0, 100000).map(i -> i / 3 % 3).toArray()), 6, "100000 trees");
        summary();
    }
}
