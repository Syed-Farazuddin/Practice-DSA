package solve.day23;

import common.*;
import java.util.*;

import static common.Check.*;

/*
 * Day 23 · Q2 · Min Stack · Medium
 * https://leetcode.com/problems/min-stack/
 *
 * A stack that supports push, pop, top and getMin, all in O(1).
 *
 * Example 1:
 *   Input:  ["MinStack", "push", "push", "push", "getMin", "pop", "top", "getMin"]
 *           [[], [-2], [0], [-3], [], [], [], []]
 *   Output: [null, null, null, null, -3, null, 0, -2]
 *
 * Constraints:
 *   - -2^31 <= val <= 2^31 - 1
 *   - pop, top and getMin are only called on a non-empty stack
 *   - at most 3 * 10^4 calls
 *
 * Hint (only after 25 min stuck): Store pairs (value, min so far), or keep a second stack of
 * minimums.
 */
public class Q2_MinStack {

    public Q2_MinStack() {
        // TODO
    }

    public void push(int val) {
        // TODO
    }

    public void pop() {
        // TODO
    }

    public int top() {
        // TODO
        return 0;
    }

    public int getMin() {
        // TODO
        return 0;
    }

    // ---------------------------------------------------------- tests: click the green ▶ next to main

    public static void main(String[] args) {
        System.out.println("\n— LeetCode example —");
        {
            var st = new Q2_MinStack();
            st.push(-2);
            st.push(0);
            st.push(-3);
            check(() -> st.getMin(), -3, "getMin() → -3");
            st.pop();
            check(() -> st.top(), 0, "top() → 0");
            check(() -> st.getMin(), -2, "getMin() → -2");
        }
        System.out.println("\n— single element —");
        {
            var st = new Q2_MinStack();
            st.push(5);
            check(() -> st.top(), 5, "top() → 5");
            check(() -> st.getMin(), 5, "getMin() → 5");
        }
        System.out.println("\n— duplicate minimums: popping one keeps the other —");
        {
            var st = new Q2_MinStack();
            st.push(1);
            st.push(1);
            st.push(2);
            check(() -> st.getMin(), 1, "getMin() → 1");
            st.pop();
            check(() -> st.getMin(), 1, "getMin() → 1");
            st.pop();
            check(() -> st.getMin(), 1, "getMin() → 1");
        }
        System.out.println("\n— increasing pushes —");
        {
            var st = new Q2_MinStack();
            st.push(1);
            st.push(2);
            st.push(3);
            check(() -> st.getMin(), 1, "getMin() → 1");
            st.pop();
            check(() -> st.getMin(), 1, "getMin() → 1");
            check(() -> st.top(), 2, "top() → 2");
        }
        System.out.println("\n— decreasing pushes —");
        {
            var st = new Q2_MinStack();
            st.push(3);
            st.push(2);
            st.push(1);
            check(() -> st.getMin(), 1, "getMin() → 1");
            st.pop();
            check(() -> st.getMin(), 2, "getMin() → 2");
            st.pop();
            check(() -> st.getMin(), 3, "getMin() → 3");
            check(() -> st.top(), 3, "top() → 3");
        }
        System.out.println("\n— empty it and reuse it —");
        {
            var st = new Q2_MinStack();
            st.push(7);
            st.pop();
            st.push(9);
            check(() -> st.getMin(), 9, "getMin() → 9");
            check(() -> st.top(), 9, "top() → 9");
        }
        System.out.println("\n— extreme values —");
        {
            var st = new Q2_MinStack();
            st.push(2147483647);
            st.push(-2147483648);
            check(() -> st.getMin(), -2147483648, "getMin() → -2147483648");
            check(() -> st.top(), -2147483648, "top() → -2147483648");
            st.pop();
            check(() -> st.getMin(), 2147483647, "getMin() → 2147483647");
            check(() -> st.top(), 2147483647, "top() → 2147483647");
        }
        System.out.println("\n— mixed —");
        {
            var st = new Q2_MinStack();
            st.push(0);
            st.push(1);
            st.push(0);
            check(() -> st.getMin(), 0, "getMin() → 0");
            st.pop();
            check(() -> st.getMin(), 0, "getMin() → 0");
            st.push(-1);
            check(() -> st.getMin(), -1, "getMin() → -1");
            check(() -> st.top(), -1, "top() → -1");
            st.pop();
            st.pop();
            check(() -> st.getMin(), 0, "getMin() → 0");
        }
        summary();
    }
}
