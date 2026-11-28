# Approaches · Stack & Monotonic Stack

Deep explanations: [`07.Stack/study/01-stack-and-monotonic-stack.md`](../07.Stack/study/01-stack-and-monotonic-stack.md).

---

## K-1 · Matching with a stack

**Spot it:** brackets, tags, "valid nesting", undo the most recent thing.

**Idea:** push openers; a closer must match the top.

**Used in:** [Valid Parentheses](../07.Stack/solve/day23/Q1_ValidParentheses.java)
**Study:** "Matching brackets"

---

## K-2 · Augmented stack

**Spot it:** `O(1)` min/max/aggregate after pushes and pops.

**Idea:** store extra info with each entry (`(value, minSoFar)`, `(price, span)`), so a pop restores the old state.

**Used in:** [Min Stack](../07.Stack/solve/day23/Q2_MinStack.java) · [Online Stock Span](../07.Stack/good_to_practice/OnlineStockSpan.java)
**Study:** "Min Stack"

---

## K-3 · Monotonic stack: next greater / smaller

**Spot it:** "next warmer day", "next greater element", "how many days until".

```java
Deque<Integer> st = new ArrayDeque<>();        // indexes, values decreasing
for (int i = 0; i < n; i++) {
    while (!st.isEmpty() && a[i] > a[st.peek()]) { int j = st.pop(); ans[j] = i - j; }
    st.push(i);
}
```

**Used in:** [Daily Temperatures](../07.Stack/solve/day23/Q3_DailyTemperatures.java) · [Next Greater Element I](../07.Stack/good_to_practice/NextGreaterElementI.java) · [Online Stock Span](../07.Stack/good_to_practice/OnlineStockSpan.java)
**Study:** "Monotonic stack"

---

## K-4 · Previous & next smaller → rectangle areas

**Spot it:** largest rectangle in a histogram, or in a binary matrix (row by row as histograms).

**Idea:** increasing stack; when bar `top` is popped by `i`, its right limit is `i` and its left limit is the new top.

```java
for (int i = 0; i <= n; i++) {
    int h = i == n ? 0 : heights[i];
    while (!st.isEmpty() && h < heights[st.peek()]) {
        int top = st.pop(), left = st.isEmpty() ? -1 : st.peek();
        best = Math.max(best, heights[top] * (i - left - 1));
    }
    st.push(i);
}
```

**Used in:** [Largest Rectangle in Histogram](../07.Stack/solve/day23/Q4_LargestRectangleInHistogram.java) · [Maximal Rectangle](../07.Stack/good_to_practice/MaximalRectangle.java)
**Study:** "Largest Rectangle in Histogram"

---

## K-5 · Contribution technique

**Spot it:** "sum of min/max over all subarrays".

**Idea:** element `i` is the min of `left[i] * right[i]` subarrays (distances to previous/next smaller). Strict on one side, non-strict on the other to handle ties.

**Used in:** [Sum of Subarray Minimums](../07.Stack/good_to_practice/SumOfSubarrayMinimums.java)
**Study:** "Contribution technique: Sum of Subarray Minimums"

---

## K-6 · Expression evaluation

**Spot it:** calculators: `+ - * /`, parentheses.

**Idea:** `* /` applied immediately to the stack top, `+ -` pushed as signed numbers; on `(` save `(result, sign)` and restart.

**Used in:** [Basic Calculator II](../07.Stack/good_to_practice/BasicCalculatorII.java) · [Basic Calculator](../07.Stack/good_to_practice/BasicCalculator.java)
**Study:** "Expression evaluation"

---

## K-7 · Stack simulation

**Spot it:** things collide or cancel with the most recent survivor (asteroids, removing adjacent duplicates).

**Used in:** [Asteroid Collision](../07.Stack/good_to_practice/AsteroidCollision.java)
**Study:** "Monotonic stack"
