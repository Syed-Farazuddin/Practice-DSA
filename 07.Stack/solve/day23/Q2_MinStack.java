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
        var st = new Q2_MinStack();
        st.push(-2);
        st.push(0);
        st.push(-3);
        check(() -> st.getMin(), -3, "getMin → -3");
        st.pop();
        check(() -> st.top(), 0, "top → 0");
        check(() -> st.getMin(), -2, "getMin → -2");
        summary();
    }
}
