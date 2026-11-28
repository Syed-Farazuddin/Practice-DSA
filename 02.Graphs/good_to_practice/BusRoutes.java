package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 3 · Bus Routes · Hard
 * https://leetcode.com/problems/bus-routes/
 *
 * routes[i] is the loop of stops bus i visits. Return the fewest buses to get from source to
 * target, or -1.
 *
 * Hint (only after 25 min stuck): BFS where the nodes are buses, not stops. Map each stop to the
 * buses that visit it.
 */
public class BusRoutes {

    public int numBusesToDestination(int[][] routes, int source, int target) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new BusRoutes();
        check(() -> s.numBusesToDestination(new int[][] {{1, 2, 7}, {3, 6, 7}}, 1, 6), 2, "change at stop 7");
        check(() -> s.numBusesToDestination(new int[][] {{7, 12}, {4, 5, 15}, {6}, {15, 19}, {9, 12, 13}}, 15, 12), -1, "unreachable");
        summary();
    }
}
