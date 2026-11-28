package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Permutation in String · Medium
 * https://leetcode.com/problems/permutation-in-string/
 *
 * Does s2 contain a permutation of s1 as a substring?
 *
 * Hint (only after 25 min stuck): Fixed-size window of length s1 with letter counts (int[26]).
 */
public class PermutationInString {

    public boolean checkInclusion(String s1, String s2) {
        // TODO
        return false;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new PermutationInString();
        check(() -> s.checkInclusion("ab", "eidbaooo"), true, "contains ba");
        check(() -> s.checkInclusion("ab", "eidboaoo"), false, "no permutation");
        summary();
    }
}
