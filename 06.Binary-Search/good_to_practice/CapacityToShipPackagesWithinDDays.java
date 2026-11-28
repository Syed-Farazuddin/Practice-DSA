package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Capacity To Ship Packages Within D Days · Medium
 * https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
 *
 * Ship packages in order, one ship load per day. Return the smallest ship capacity that ships
 * everything within days days.
 *
 * Hint (only after 25 min stuck): Binary search on capacity between max(weights) and sum(weights).
 */
public class CapacityToShipPackagesWithinDDays {

    public int shipWithinDays(int[] weights, int days) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new CapacityToShipPackagesWithinDDays();
        check(() -> s.shipWithinDays(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5), 15, "example 1");
        check(() -> s.shipWithinDays(new int[] {3, 2, 2, 4, 1, 4}, 3), 6, "example 2");
        check(() -> s.shipWithinDays(new int[] {1, 2, 3, 1, 1}, 4), 3, "example 3");
        summary();
    }
}
