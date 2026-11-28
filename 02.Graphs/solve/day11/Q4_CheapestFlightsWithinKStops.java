package solve.day11;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 11 · Q4 · Cheapest Flights Within K Stops · Medium
 * https://leetcode.com/problems/cheapest-flights-within-k-stops/
 *
 * flights[i] = [from, to, price]. Return the cheapest price from src to dst with at most k stops,
 * or -1.
 *
 * Hint (only after 25 min stuck): Bellman-Ford for k + 1 rounds, relaxing from a copy of the
 * previous round's distances.
 */
public class Q4_CheapestFlightsWithinKStops {

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_CheapestFlightsWithinKStops();
        check(() -> s.findCheapestPrice(4, new int[][] {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}},
                0, 3, 1), 700, "k = 1");
        check(() -> s.findCheapestPrice(3, new int[][] {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 1), 200, "one stop is cheaper");
        check(() -> s.findCheapestPrice(3, new int[][] {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 0), 500, "no stops allowed");
        summary();
    }
}
