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
 * Example 1:
 *   Input:  tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
 *   Output: ["JFK","MUC","LHR","SFO","SJC"]
 *   Why:    Only one way to use every ticket.
 *
 * Example 2:
 *   Input:  tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
 *   Output: ["JFK","ATL","JFK","SFO","ATL","SFO"]
 *   Why:    JFK → SFO → ... is also valid but larger in lexical order.
 *
 * Constraints:
 *   - 1 <= tickets.length <= 300
 *   - airports are 3 uppercase letters
 *   - at least one valid itinerary exists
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
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "SFO"}, {"JFK", "ATL"}, {"SFO", "ATL"}, {"ATL", "JFK"}, {"ATL", "SFO"}})),
                list("JFK", "ATL", "JFK", "SFO", "ATL", "SFO"), "smallest order");
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "AAA"}})), list("JFK", "AAA"), "one ticket");
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "KUL"}, {"JFK", "NRT"}, {"NRT", "JFK"}})),
                list("JFK", "NRT", "JFK", "KUL"), "smallest first move is a dead end (KUL)");
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "ATL"}, {"ATL", "JFK"}})),
                list("JFK", "ATL", "JFK"), "round trip");
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "BBB"}, {"BBB", "JFK"}})),
                list("JFK", "AAA", "JFK", "BBB", "JFK"), "two loops back to JFK");
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "AAA"}, {"JFK", "AAA"}, {"AAA", "JFK"}})),
                list("JFK", "AAA", "JFK", "AAA"), "duplicate tickets");
        check(() -> s.findItinerary(strLists(new String[][] {{"EZE", "AXA"}, {"TIA", "ANU"}, {"ANU", "JFK"}, {"JFK", "ANU"}, {"ANU", "EZE"}, {"TIA", "ANU"}, {"AXA", "TIA"}, {"TIA", "JFK"}, {"ANU", "TIA"}, {"JFK", "TIA"}})),
                list("JFK", "ANU", "EZE", "AXA", "TIA", "ANU", "JFK", "TIA", "ANU", "TIA", "JFK"), "10 tickets with repeats");
        check(() -> s.findItinerary(strLists(new String[][] {{"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}, {"JFK", "AAA"}, {"AAA", "JFK"}})),
                list("JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK", "AAA", "JFK"), "300 tickets back and forth");
        summary();
    }
}
