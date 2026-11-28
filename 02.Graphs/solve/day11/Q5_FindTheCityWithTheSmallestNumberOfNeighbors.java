package solve.day11;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 11 · Q5 · Find the City With the Smallest Number of Neighbors at a Threshold Distance ·
 * Medium
 * https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-
 * threshold-distance/
 *
 * Weighted undirected graph. For each city, count the cities reachable within distanceThreshold.
 * Return the city with the smallest count; on a tie, the one with the larger number.
 *
 * Hint (only after 25 min stuck): All-pairs shortest paths: Floyd-Warshall.
 */
public class Q5_FindTheCityWithTheSmallestNumberOfNeighbors {

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q5_FindTheCityWithTheSmallestNumberOfNeighbors();
        check(() -> s.findTheCity(4, new int[][] {{0, 1, 3}, {1, 2, 1}, {1, 3, 4}, {2, 3, 1}}, 4), 3, "example 1");
        check(() -> s.findTheCity(5, new int[][] {{0, 1, 2}, {0, 4, 8}, {1, 2, 3}, {1, 4, 2}, {2, 3, 1}, {3, 4, 1}}, 2),
                0, "example 2");
        summary();
    }
}
