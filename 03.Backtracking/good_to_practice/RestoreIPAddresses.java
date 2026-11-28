package good_to_practice;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Extra 2 · Restore IP Addresses · Medium
 * https://leetcode.com/problems/restore-ip-addresses/
 *
 * Insert three dots into the digit string to form every valid IPv4 address (no leading zeros,
 * 0-255).
 *
 * Example 1:
 *   Input:  s = "25525511135"
 *   Output: ["255.255.11.135","255.255.111.35"]
 *   Why:    Only two ways to split it into four parts that are each 0-255.
 *
 * Constraints:
 *   - 1 <= s.length <= 20
 *   - s has digits only
 *
 * Hint (only after 25 min stuck): 4 levels of recursion, each taking 1-3 digits.
 */
public class RestoreIPAddresses {

    public List<String> restoreIpAddresses(String s) {
        // TODO
        return new ArrayList<>();
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        var s = new RestoreIPAddresses();
        checkUnordered(() -> s.restoreIpAddresses("25525511135"), list("255.255.11.135", "255.255.111.35"), "25525511135");
        checkUnordered(() -> s.restoreIpAddresses("0000"), list("0.0.0.0"), "0000");
        checkUnordered(() -> s.restoreIpAddresses("101023"),
                list("1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3"), "101023");
        checkUnordered(() -> s.restoreIpAddresses("1111"), list("1.1.1.1"), "1111");
        checkUnordered(() -> s.restoreIpAddresses("111"), list(), "too short → none");
        checkUnordered(() -> s.restoreIpAddresses("1"), list(), "one digit");
        checkUnordered(() -> s.restoreIpAddresses("1234567890123"), list(), "13 digits: too long");
        checkUnordered(() -> s.restoreIpAddresses("255255255255"), list("255.255.255.255"), "all 255s");
        checkUnordered(() -> s.restoreIpAddresses("256256256256"), list(), "256 is out of range");
        checkUnordered(() -> s.restoreIpAddresses("010010"), list("0.10.0.10", "0.100.1.0"), "leading zeros are not allowed");
        checkUnordered(() -> s.restoreIpAddresses("000256"), list(), "000256");
        checkUnordered(() -> s.restoreIpAddresses("172162541"),
                list("17.216.25.41", "17.216.254.1", "172.16.25.41", "172.16.254.1", "172.162.5.41", "172.162.54.1"), "172162541");
        checkUnordered(() -> s.restoreIpAddresses("19216811"),
                list("1.92.168.11", "19.2.168.11", "19.21.68.11", "19.216.8.11", "19.216.81.1", "192.1.68.11", "192.16.8.11", "192.16.81.1", "192.168.1.1"), "19216811");
        checkUnordered(() -> s.restoreIpAddresses("99999999999999999999"), list(), "20 digits");
        summary();
    }
}
