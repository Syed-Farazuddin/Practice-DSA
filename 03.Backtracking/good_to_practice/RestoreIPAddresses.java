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
        summary();
    }
}
