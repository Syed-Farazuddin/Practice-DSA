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
 * Example 1:
 *   Input:  weights = [1,2,3,4,5,6,7,8,9,10], days = 5
 *   Output: 15
 *   Why:    [1..5] [6,7] [8] [9] [10] with capacity 15.
 *
 * Constraints:
 *   - 1 <= days <= weights.length <= 5 * 10^4
 *   - 1 <= weights[i] <= 500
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
        check(() -> s.shipWithinDays(new int[] {7}, 1), 7, "one package");
        check(() -> s.shipWithinDays(new int[] {1, 2, 3}, 1), 6, "one day → total weight");
        check(() -> s.shipWithinDays(new int[] {1, 2, 3}, 3), 3, "days = n → heaviest package");
        check(() -> s.shipWithinDays(new int[] {5, 5, 5, 5}, 2), 10, "equal packages");
        check(() -> s.shipWithinDays(new int[] {10, 1, 1, 1, 1}, 2), 10, "heavy package first");
        check(() -> s.shipWithinDays(new int[] {1, 1, 1, 1, 10}, 2), 10, "heavy package last");
        check(() -> s.shipWithinDays(filled(50000, 500), 1), 25000000, "50000 packages, 1 day");
        check(() -> s.shipWithinDays(rand(50000, 1, 500, 2), 37), 339969, "50000 random packages, 37 days");
        summary();
    }
}
