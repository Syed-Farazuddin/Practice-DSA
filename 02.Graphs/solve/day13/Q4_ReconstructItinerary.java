package solve.day13;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 13 · Q4 · Reconstruct Itinerary · Hard
 * https://leetcode.com/problems/reconstruct-itinerary/
 *
 * Use every ticket [from, to] exactly once, starting from "JFK". If several itineraries work,
 * return the lexicographically smallest.
 *
 * Hint (only after 25 min stuck): Eulerian path (Hierholzer): DFS taking the smallest destination
 * first; add a node after its edges are used.
 */
public class Q4_ReconstructItinerary {

    public List<String> findItinerary(List<List<String>> tickets) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q4_ReconstructItinerary();
        check(() -> s.findItinerary(strLists(new String[][] {{"MUC", "LHR"}, {"JFK", "MUC"}, {"SFO", "SJC"}, {"LHR", "SFO"}})),
                list("JFK", "MUC", "LHR", "SFO", "SJC"), "one path");
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "SFO"}, {"JFK", "ATL"}, {"SFO", "ATL"},
                {"ATL", "JFK"}, {"ATL", "SFO"}})), list("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"), "smallest order");
        summary();
    }
}
