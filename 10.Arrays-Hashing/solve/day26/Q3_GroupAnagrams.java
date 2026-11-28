package solve.day26;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 26 · Q3 · Group Anagrams · Medium
 * https://leetcode.com/problems/group-anagrams/
 *
 * Group the strings that are anagrams of each other. Any order.
 *
 * Hint (only after 25 min stuck): Key = the sorted characters (or a 26-count signature). Map key →
 * list.
 */
public class Q3_GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new Q3_GroupAnagrams();
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"eat", "tea", "tan", "ate", "nat", "bat"}),
                strLists(new String[][] {{"bat"}, {"nat", "tan"}, {"ate", "eat", "tea"}}), "example 1");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {""}), strLists(new String[][] {{""}}), "empty string");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"a"}), strLists(new String[][] {{"a"}}), "one string");
        summary();
    }
}
