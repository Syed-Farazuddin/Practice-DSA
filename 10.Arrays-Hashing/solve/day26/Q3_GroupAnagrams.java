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

//Notes : It took me 21 minutes to sovle this question.....

public class Q3_GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
       return bestSol(strs);
    }

    public List<List<String>> mySol(String[] strs){
        List<List<String>> list = new ArrayList<>();
        HashSet<String> stringSet = new HashSet<>();
        for(int i = 0; i < strs.length ; i++){
            String curr = strs[i];
            ArrayList<String> anagrams = new ArrayList<>();
            if(!stringSet.contains(curr)){
                stringSet.add(curr);
                anagrams.add(curr);
            }else {
                continue;
            }
            for(int j = i+1 ; j < strs.length; j++){
                String str = strs[j];
                if(isAnagram(curr,str)) {
                    stringSet.add(str);
                    anagrams.add(str);
                }
            }

            if(!anagrams.isEmpty()){
                list.add(anagrams);
            }
        }
        return list;
    }

    public List<List<String>> bestSol(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) count[c - 'a']++;
            System.out.println(Arrays.toString(count));
            StringBuilder key = new StringBuilder();
            for (int n : count) key.append(n).append('#');
            System.out.println(key);
            groups.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }

    public boolean isAnagram(String str1, String str2){
        if(str1.length() != str2.length()) return false;

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for(int i = 0; i < str1.length() ; i++) {
            char ch = str1.charAt(i);
            char ch1 = str2.charAt(i);
            map1.put(ch, map1.getOrDefault(ch,0) + 1);
            map2.put(ch1, map2.getOrDefault(ch1,0) + 1);
        }

        for(int i = 0; i < str1.length(); i++) {
            char curr = str1.charAt(i);
            if(!Objects.equals(map1.getOrDefault(curr, 0), map2.getOrDefault(curr, 0))){
                return false;
            }
        }
        return true;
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
