# Day 23 · Hints · Stacks & monotonic stacks

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Valid Parentheses · [`Q1_ValidParentheses.java`](../solve/day23/Q1_ValidParentheses.java)

<details><summary>Hint 1 · Nudge</summary>

When you see a closing bracket, which opening bracket must it match: the first one you saw, or the most recent unmatched one?
</details>

<details><summary>Hint 2 · Approach</summary>

The most recent one: last in, first out. **K-1 · matching with a stack**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Push openers. On a closer: stack empty or top doesn't match → false; else pop. At the end the stack must be empty. (Trick: push the **expected closer** instead.)
</details>

---

## Q2 · Min Stack · [`Q2_MinStack.java`](../solve/day23/Q2_MinStack.java)

<details><summary>Hint 1 · Nudge</summary>

After a pop, the min may go back to an older value. So you need to remember the min **as it was** at each level of the stack.
</details>

<details><summary>Hint 2 · Approach</summary>

Store the min-so-far alongside each value. **K-2 · augmented stack**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Push `int[]{val, min(val, currentMin)}`. `getMin()` = `peek()[1]`. All `O(1)`.
</details>

---

## Q3 · Daily Temperatures · [`Q3_DailyTemperatures.java`](../solve/day23/Q3_DailyTemperatures.java)

<details><summary>Hint 1 · Nudge</summary>

Days still waiting for a warmer day: in what order are their temperatures, from bottom to top of a stack? When a warm day arrives, who does it answer?
</details>

<details><summary>Hint 2 · Approach</summary>

Waiting days form a **decreasing** stack. A warmer day pops (and answers) every cooler day on top. **K-3 · monotonic stack (next greater)**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Stack of **indexes**. `while (!st.isEmpty() && t[i] > t[st.peek()]) { j = st.pop(); ans[j] = i - j; } st.push(i);`
</details>

---

## Q4 · Largest Rectangle in Histogram · [`Q4_LargestRectangleInHistogram.java`](../solve/day23/Q4_LargestRectangleInHistogram.java)

<details><summary>Hint 1 · Nudge</summary>

Suppose bar `i` is the **shortest** bar in the rectangle. How far left and right can the rectangle stretch?
</details>

<details><summary>Hint 2 · Approach</summary>

Until the previous smaller and next smaller bars. Width = `next - prev - 1`. Find both with an **increasing** monotonic stack. **K-4 · previous / next smaller**.
</details>

<details><summary>Hint 3 · Almost there</summary>

One pass: loop `i = 0..n` with height 0 at `i == n`. While `h[i] < h[top]`: pop `top`, `left = stack empty ? -1 : peek()`, `area = h[top] * (i - left - 1)`. Then push `i`.
</details>

---

## Q5 · Trapping Rain Water · [`Q5_TrappingRainWater.java`](../solve/day23/Q5_TrappingRainWater.java)

<details><summary>Hint 1 · Nudge</summary>

Look at a single position `i`. How high can water stand above it? What two walls decide that?
</details>

<details><summary>Hint 2 · Approach</summary>

`min(maxLeft, maxRight) - height[i]`. Precompute both max arrays, or use two pointers moving the side with the smaller max. **W-9 · two pointers** (a stack version exists too).
</details>

<details><summary>Hint 3 · Almost there</summary>

`l = 0, r = n-1`. If `lMax <= rMax` (after updating with `h[l]`, `h[r]`): water += `lMax - h[l]`, `l++`. Else same on the right. The smaller side is safe because the other side is guaranteed at least as tall.
</details>
