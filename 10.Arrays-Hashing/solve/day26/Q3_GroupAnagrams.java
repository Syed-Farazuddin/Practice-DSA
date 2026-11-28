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
 * Example 1:
 *   Input:  strs = ["eat","tea","tan","ate","nat","bat"]
 *   Output: [["eat","tea","ate"],["tan","nat"],["bat"]]
 *   Why:    eat/tea/ate, tan/nat, bat.
 *
 * Constraints:
 *   - 1 <= strs.length <= 10^4
 *   - 0 <= strs[i].length <= 100
 *   - lowercase English letters only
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
                strLists(new String[][] {{"eat", "tea", "ate"}, {"tan", "nat"}, {"bat"}}), "example 1");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {""}), strLists(new String[][] {{""}}), "empty string");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"a"}), strLists(new String[][] {{"a"}}), "one string");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"", ""}),
                strLists(new String[][] {{"", ""}}), "two empty strings group together");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"a", "b", "a"}),
                strLists(new String[][] {{"a", "a"}, {"b"}}), "duplicate strings stay in the group");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"abc", "bca", "cab", "xyz"}),
                strLists(new String[][] {{"abc", "bca", "cab"}, {"xyz"}}), "one group of 3 + a loner");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"ab", "ba", "abc"}),
                strLists(new String[][] {{"ab", "ba"}, {"abc"}}), "same letters, different lengths");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"aab", "aba", "abb"}),
                strLists(new String[][] {{"aab", "aba"}, {"abb"}}), "letter counts matter, not just the set");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"bdddddddddd", "bbbbbbbbbbc"}),
                strLists(new String[][] {{"bdddddddddd"}, {"bbbbbbbbbbc"}}), "sum-of-letters hash collisions");
        checkUnorderedDeep(() -> s.groupAnagrams(new String[] {"tin", "ram", "zip", "cry", "pus", "jon", "zip", "pyx"}),
                strLists(new String[][] {{"tin"}, {"ram"}, {"zip", "zip"}, {"cry"}, {"pus"}, {"jon"}, {"pyx"}}), "no anagrams except the duplicate zip");
        summary();
    }
}
