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
 * Example 1:
 *   Input:  accounts = [["John","johnsmith@mail.com","john_newyork@mail.com"],["John","johnsmith@mail.com","john00@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
 *   Output: [["John","john00@mail.com","john_newyork@mail.com","johnsmith@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
 *   Why:    The first two accounts share johnsmith@mail.com, so they merge. The third John has no
 *             shared email and stays separate.
 *
 * Constraints:
 *   - 1 <= accounts.length <= 1000
 *   - 2 <= accounts[i].length <= 10
 *   - every email is unique to one person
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
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"John", "johnsmith@mail.com", "john_newyork@mail.com"}, {"John", "johnsmith@mail.com", "john00@mail.com"}, {"Mary", "mary@mail.com"}, {"John", "johnnybravo@mail.com"}})),
                strLists(new String[][] {{"John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"}, {"Mary", "mary@mail.com"}, {"John", "johnnybravo@mail.com"}}), "two Johns, one Mary");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"A", "a@x"}})),
                strLists(new String[][] {{"A", "a@x"}}), "one account");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"A", "b@x", "a@x"}})),
                strLists(new String[][] {{"A", "a@x", "b@x"}}), "emails get sorted");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"A", "a@x", "a@x"}})),
                strLists(new String[][] {{"A", "a@x"}}), "duplicate email inside one account");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"A", "a@x"}, {"A", "a@x"}})),
                strLists(new String[][] {{"A", "a@x"}}), "identical accounts merge");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"A", "a@x"}, {"A", "b@x"}})),
                strLists(new String[][] {{"A", "a@x"}, {"A", "b@x"}}), "same name, no shared email: stay separate");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"A", "a@x", "b@x"}, {"A", "c@x", "d@x"}, {"A", "b@x", "c@x"}})),
                strLists(new String[][] {{"A", "a@x", "b@x", "c@x", "d@x"}}), "third account bridges the first two");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"A", "1@x", "2@x"}, {"A", "3@x", "4@x"}, {"A", "5@x", "6@x"}, {"A", "2@x", "3@x"}, {"A", "4@x", "5@x"}})),
                strLists(new String[][] {{"A", "1@x", "2@x", "3@x", "4@x", "5@x", "6@x"}}), "chain of five accounts");
        checkUnordered(() -> s.accountsMerge(strLists(new String[][] {{"Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"}, {"Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin0@m.co"}, {"Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"}, {"Hanzo", "Hanzo3@m.co", "Hanzo1@m.co", "Hanzo0@m.co"}, {"Fern", "Fern5@m.co", "Fern1@m.co", "Fern0@m.co"}})),
                strLists(new String[][] {{"Gabe", "Gabe0@m.co", "Gabe1@m.co", "Gabe3@m.co"}, {"Kevin", "Kevin0@m.co", "Kevin3@m.co", "Kevin5@m.co"}, {"Ethan", "Ethan0@m.co", "Ethan4@m.co", "Ethan5@m.co"}, {"Hanzo", "Hanzo0@m.co", "Hanzo1@m.co", "Hanzo3@m.co"}, {"Fern", "Fern0@m.co", "Fern1@m.co", "Fern5@m.co"}}), "five people, nothing to merge");
        summary();
    }
}
