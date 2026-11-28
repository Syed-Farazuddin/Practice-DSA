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
 * Example 1:
 *   Input:  n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
 *   Output: 3
 *   Why:    Cities 0 and 3 both reach 2 others; pick the larger number, 3.
 *
 * Constraints:
 *   - 2 <= n <= 100
 *   - 1 <= edges.length <= n * (n - 1) / 2
 *   - 1 <= weight, distanceThreshold <= 10^4
 *   - all pairs are distinct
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
        check(() -> s.findTheCity(2, new int[][] {{0, 1, 5}}, 4), 1, "edge too long: both reach 0, pick 1");
        check(() -> s.findTheCity(2, new int[][] {{0, 1, 5}}, 5), 1, "threshold exactly the edge (<= counts)");
        check(() -> s.findTheCity(3, new int[][] {{0, 1, 1}}, 10), 2, "an isolated city wins");
        check(() -> s.findTheCity(3, new int[][] {{0, 1, 1}, {1, 2, 1}, {0, 2, 10}}, 2), 2, "indirect path is shorter");
        check(() -> s.findTheCity(4, new int[][] {{0, 1, 1}, {1, 2, 1}, {2, 3, 1}}, 1), 3, "path of 4, threshold 1");
        check(() -> s.findTheCity(6, new int[][] {{0, 1, 10}, {0, 2, 1}, {2, 3, 1}, {1, 3, 1}, {1, 4, 1}, {4, 5, 10}}, 20),
                5, "6 cities");
        check(() -> s.findTheCity(5, new int[][] {{0, 1, 1}, {0, 2, 1}, {0, 3, 1}, {0, 4, 1}}, 1),
                4, "star: every leaf ties, pick the largest");
        check(() -> s.findTheCity(100, new int[][] {{0, 1, 1}, {1, 2, 38}, {2, 3, 75}, {3, 4, 12}, {4, 5, 49}, {5, 6, 86}, {6, 7, 23}, {7, 8, 60}, {8, 9, 97}, {9, 10, 34}, {10, 11, 71}, {11, 12, 8}, {12, 13, 45}, {13, 14, 82}, {14, 15, 19}, {15, 16, 56}, {16, 17, 93}, {17, 18, 30}, {18, 19, 67}, {19, 20, 4}, {20, 21, 41}, {21, 22, 78}, {22, 23, 15}, {23, 24, 52}, {24, 25, 89}, {25, 26, 26}, {26, 27, 63}, {27, 28, 100}, {28, 29, 37}, {29, 30, 74}, {30, 31, 11}, {31, 32, 48}, {32, 33, 85}, {33, 34, 22}, {34, 35, 59}, {35, 36, 96}, {36, 37, 33}, {37, 38, 70}, {38, 39, 7}, {39, 40, 44}, {40, 41, 81}, {41, 42, 18}, {42, 43, 55}, {43, 44, 92}, {44, 45, 29}, {45, 46, 66}, {46, 47, 3}, {47, 48, 40}, {48, 49, 77}, {49, 50, 14}, {50, 51, 51}, {51, 52, 88}, {52, 53, 25}, {53, 54, 62}, {54, 55, 99}, {55, 56, 36}, {56, 57, 73}, {57, 58, 10}, {58, 59, 47}, {59, 60, 84}, {60, 61, 21}, {61, 62, 58}, {62, 63, 95}, {63, 64, 32}, {64, 65, 69}, {65, 66, 6}, {66, 67, 43}, {67, 68, 80}, {68, 69, 17}, {69, 70, 54}, {70, 71, 91}, {71, 72, 28}, {72, 73, 65}, {73, 74, 2}, {74, 75, 39}, {75, 76, 76}, {76, 77, 13}, {77, 78, 50}, {78, 79, 87}, {79, 80, 24}, {80, 81, 61}, {81, 82, 98}, {82, 83, 35}, {83, 84, 72}, {84, 85, 9}, {85, 86, 46}, {86, 87, 83}, {87, 88, 20}, {88, 89, 57}, {89, 90, 94}, {90, 91, 31}, {91, 92, 68}, {92, 93, 5}, {93, 94, 42}, {94, 95, 79}, {95, 96, 16}, {96, 97, 53}, {97, 98, 90}, {98, 99, 27}}, 150),
                99, "100 cities on a weighted line");
        summary();
    }
}
