# Stacks and Monotonic Stacks

A **stack** is LIFO (last in, first out): push, pop and peek are O(1).
In Java use `ArrayDeque` (not the old synchronized `Stack` class):

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(x); stack.pop(); stack.peek(); stack.isEmpty();
```

Use a stack whenever the **most recent unfinished thing** must be handled first: matching brackets, undo, nested
expressions, DFS, and "the previous element that ...".

## Matching brackets

```java
boolean isValid(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
        if (c == '(') stack.push(')');
        else if (c == '[') stack.push(']');
        else if (c == '{') stack.push('}');
        else if (stack.isEmpty() || stack.pop() != c) return false;
    }
    return stack.isEmpty();
}
```

## Min Stack

Push pairs `{value, minSoFar}`: the min of the stack is always on top, O(1).

## Monotonic stack

A stack whose elements are kept **increasing** (or decreasing). When a new element breaks the order, pop until it
doesn't: each popped element has just found its **next smaller/greater element**. Every element is pushed and popped
once: **O(n)** total.

### Next Greater Element (decreasing stack)

```java
int[] nextGreater(int[] nums) {
    int n = nums.length;
    int[] res = new int[n];
    Arrays.fill(res, -1);
    Deque<Integer> stack = new ArrayDeque<>();            // indexes; their values decrease
    for (int i = 0; i < n; i++) {
        while (!stack.isEmpty() && nums[stack.peek()] < nums[i])
            res[stack.pop()] = nums[i];                    // nums[i] is the next greater for the popped index
        stack.push(i);
    }
    return res;
}
```

| Want | Stack order | Pop while |
|---|---|---|
| Next **greater** | decreasing | `nums[top] < nums[i]` |
| Next **smaller** | increasing | `nums[top] > nums[i]` |
| Previous greater / smaller | same stacks: after popping, the **top** is the previous one | |
| Circular array | loop `i` from `0` to `2n - 1`, use `i % n` | |

Store **indexes**, not values: you usually need distances (Daily Temperatures: `i - top`) or widths.

## Largest Rectangle in Histogram

For each bar, the largest rectangle using its full height stretches from the previous smaller bar to the next smaller bar.

```java
int largestRectangleArea(int[] h) {
    Deque<Integer> stack = new ArrayDeque<>();            // increasing heights
    int best = 0;
    for (int i = 0; i <= h.length; i++) {
        int cur = i == h.length ? 0 : h[i];              // a 0 at the end flushes the stack
        while (!stack.isEmpty() && h[stack.peek()] > cur) {
            int height = h[stack.pop()];
            int left = stack.isEmpty() ? -1 : stack.peek(); // previous smaller
            best = Math.max(best, height * (i - left - 1)); // i = next smaller
        }
        stack.push(i);
    }
    return best;
}
```

**Maximal Rectangle** (a 0/1 grid): build a histogram per row (`heights[j] = matrix[i][j] == '1' ? heights[j] + 1 : 0`)
and run the function above on each row.

## Trapping Rain Water

Water above bar `i` = `min(maxLeft, maxRight) - height[i]`.

- **Two pointers** (O(1) space): move the side with the smaller max inward; that side's water is decided by its own max.
- **Stack:** pop when you find a taller bar; the popped bar is a "bottom" between the new top (left wall) and `i` (right wall).

## Expression evaluation

- **Basic Calculator II** (`+ - * /`, no parentheses): keep the last operator; push `+num` / `-num`; for `*` and `/`
  pop, compute and push back. The answer is the sum of the stack.
- **Basic Calculator** (`+ -` and parentheses): keep `result` and `sign`; on `(` push both and reset; on `)` pop:
  `result = poppedResult + poppedSign * result`.

## Contribution technique: Sum of Subarray Minimums

Instead of looking at every subarray, ask how many subarrays have `arr[i]` as their minimum:
`left[i]` = distance to the previous smaller element, `right[i]` = distance to the next smaller-or-equal one
(strict on one side, non-strict on the other, so ties aren't counted twice).
`answer = Σ arr[i] · left[i] · right[i]`. Both distances come from monotonic stacks.
