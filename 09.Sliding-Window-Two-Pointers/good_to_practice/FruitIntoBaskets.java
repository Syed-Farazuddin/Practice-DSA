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
        summary();
    }
}
