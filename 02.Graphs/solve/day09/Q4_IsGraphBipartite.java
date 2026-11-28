package solve.day09;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 9 · Q4 · Is Graph Bipartite? · Medium
 * https://leetcode.com/problems/is-graph-bipartite/
 *
 * graph[i] lists the neighbours of node i (undirected). Can the nodes be split into two groups so
 * that every edge goes between the groups?
 *
 * Example 1:
 *   Input:  graph = [[1,2,3],[0,2],[0,1,3],[0,2]]
 *   Output: false
 *   Why:    0-1-2 is an odd cycle, so two colours are not enough.
 *
 * Example 2:
 *   Input:  graph = [[1,3],[0,2],[1,3],[0,2]]
 *   Output: true
 *   Why:    Groups {0, 2} and {1, 3}.
 *
 * Constraints:
 *   - 1 <= n <= 100
 *   - graph[u] has no self-loops or duplicates
 *   - if v is in graph[u], u is in graph[v]
 *   - the graph may be disconnected
 *
 * Hint (only after 25 min stuck): Colour with BFS/DFS: neighbours must get the opposite colour.
 * The graph may be disconnected.
 */
public class Q4_IsGraphBipartite {

    public boolean isBipartite(int[][] graph) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_IsGraphBipartite();
        check(() -> s.isBipartite(new int[][] {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}), false, "has a triangle");
        check(() -> s.isBipartite(new int[][] {{1, 3}, {0, 2}, {1, 3}, {0, 2}}), true, "square");
        check(() -> s.isBipartite(new int[][] {{}}), true, "one node, no edges");
        check(() -> s.isBipartite(new int[][] {{1}, {0}}), true, "one edge");
        check(() -> s.isBipartite(new int[][] {{}, {}, {}}), true, "three isolated nodes");
        check(() -> s.isBipartite(new int[][] {{1}, {0}, {3}, {2}}), true, "two separate edges");
        check(() -> s.isBipartite(new int[][] {{1}, {0}, {3, 4}, {2, 4}, {2, 3}}),
                false, "disconnected: second component is a triangle");
        check(() -> s.isBipartite(new int[][] {{}, {2, 4, 6}, {1, 4, 8, 9}, {7, 8}, {1, 2, 8, 9}, {6, 9}, {1, 5, 7, 8, 9}, {3, 6, 9}, {2, 3, 4, 6, 9}, {2, 4, 5, 6, 7, 8}}),
                false, "10 nodes, not bipartite");
        check(() -> s.isBipartite(new int[][] {{5, 1}, {0, 2}, {1, 3}, {2, 4}, {3, 5}, {4, 0}}), true, "even cycle of 6");
        check(() -> s.isBipartite(new int[][] {{6, 1}, {0, 2}, {1, 3}, {2, 4}, {3, 5}, {4, 6}, {5, 0}}), false, "odd cycle of 7");
        check(() -> s.isBipartite(new int[][] {{1, 2, 3}, {0}, {0}, {0}}), true, "star");
        check(() -> s.isBipartite(new int[][] {{99, 1}, {0, 2}, {1, 3}, {2, 4}, {3, 5}, {4, 6}, {5, 7}, {6, 8}, {7, 9}, {8, 10}, {9, 11}, {10, 12}, {11, 13}, {12, 14}, {13, 15}, {14, 16}, {15, 17}, {16, 18}, {17, 19}, {18, 20}, {19, 21}, {20, 22}, {21, 23}, {22, 24}, {23, 25}, {24, 26}, {25, 27}, {26, 28}, {27, 29}, {28, 30}, {29, 31}, {30, 32}, {31, 33}, {32, 34}, {33, 35}, {34, 36}, {35, 37}, {36, 38}, {37, 39}, {38, 40}, {39, 41}, {40, 42}, {41, 43}, {42, 44}, {43, 45}, {44, 46}, {45, 47}, {46, 48}, {47, 49}, {48, 50}, {49, 51}, {50, 52}, {51, 53}, {52, 54}, {53, 55}, {54, 56}, {55, 57}, {56, 58}, {57, 59}, {58, 60}, {59, 61}, {60, 62}, {61, 63}, {62, 64}, {63, 65}, {64, 66}, {65, 67}, {66, 68}, {67, 69}, {68, 70}, {69, 71}, {70, 72}, {71, 73}, {72, 74}, {73, 75}, {74, 76}, {75, 77}, {76, 78}, {77, 79}, {78, 80}, {79, 81}, {80, 82}, {81, 83}, {82, 84}, {83, 85}, {84, 86}, {85, 87}, {86, 88}, {87, 89}, {88, 90}, {89, 91}, {90, 92}, {91, 93}, {92, 94}, {93, 95}, {94, 96}, {95, 97}, {96, 98}, {97, 99}, {98, 0}}),
                true, "cycle of 100");
        summary();
    }
}
