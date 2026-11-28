package solve.day12;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 12 · Q3 · Accounts Merge · Medium
 * https://leetcode.com/problems/accounts-merge/
 *
 * Each account is [name, email1, email2, ...]. Accounts sharing any email belong to the same
 * person. Merge them: return [name, sorted emails...] per person, in any order.
 *
 * Hint (only after 25 min stuck): Union-Find over emails (or over account indexes), then group and
 * sort.
 */
public class Q3_AccountsMerge {

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_AccountsMerge();
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {
                {"John", "johnsmith@mail.com", "john_newyork@mail.com"},
                {"John", "johnsmith@mail.com", "john00@mail.com"},
                {"Mary", "mary@mail.com"},
                {"John", "johnnybravo@mail.com"}})),
                strLists(new String[][] {
                {"John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"},
                {"Mary", "mary@mail.com"},
                {"John", "johnnybravo@mail.com"}}), "two Johns, one Mary");
        summary();
    }
}
