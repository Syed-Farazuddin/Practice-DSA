# Good to practice · Hints · Stack

Open one hint at a time. 10 more minutes after each.

---

## 1 · Next Greater Element I · [`NextGreaterElementI.java`](../good_to_practice/NextGreaterElementI.java)

<details><summary>Hint 1 · Nudge</summary>

It's Daily Temperatures, but you want the **value** of the next greater element, and only for some numbers.
</details>

<details><summary>Hint 2 · Approach</summary>

Run a monotonic stack over `nums2`, filling a map `value → next greater`. Answer `nums1` from the map. **K-3**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Values are distinct, so a `HashMap<Integer, Integer>` works. Missing → `-1`.
</details>

---

## 2 · Asteroid Collision · [`AsteroidCollision.java`](../good_to_practice/AsteroidCollision.java)

<details><summary>Hint 1 · Nudge</summary>

Only a right-moving asteroid followed by a left-moving one can collide. Who does a new left-moving asteroid hit first?
</details>

<details><summary>Hint 2 · Approach</summary>

The most recent surviving right-mover: the top of a stack. **K-7 · stack simulation**.
</details>

<details><summary>Hint 3 · Almost there</summary>

For negative `a`: while top `> 0` and top `< -a`, pop. Then: top `== -a` → pop, destroyed both; top `> 0` → `a` destroyed; else push `a`.
</details>

---

## 3 · Online Stock Span · [`OnlineStockSpan.java`](../good_to_practice/OnlineStockSpan.java)

<details><summary>Hint 1 · Nudge</summary>

Once today's price is higher than an older day's, that older day can never be the "blocker" for a future day. So?
</details>

<details><summary>Hint 2 · Approach</summary>

Pop it, but keep its span. Stack of `(price, span)`. **K-2 + K-3**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`span = 1; while (top.price <= price) span += pop().span; push(price, span); return span;`
</details>

---

## 4 · Sum of Subarray Minimums · [`SumOfSubarrayMinimums.java`](../good_to_practice/SumOfSubarrayMinimums.java)

<details><summary>Hint 1 · Nudge</summary>

Flip the sum: instead of each subarray's minimum, ask for each element "in how many subarrays am I the minimum?"
</details>

<details><summary>Hint 2 · Approach</summary>

`left[i]` = distance to the previous smaller, `right[i]` = distance to the next smaller. Count = `left * right`. **K-5 · contribution technique**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Duplicates: use strict `<` on one side and `<=` on the other, so equal minimums aren't counted twice. Sum `arr[i] * left * right` mod `1e9+7` as `long`.
</details>

---

## 5 · Basic Calculator II · [`BasicCalculatorII.java`](../good_to_practice/BasicCalculatorII.java)

<details><summary>Hint 1 · Nudge</summary>

`*` and `/` must happen before `+` and `-`. If you push every term as a signed number, when do `*` and `/` get applied?
</details>

<details><summary>Hint 2 · Approach</summary>

Immediately, to the top of the stack. At the end, sum the stack. **K-6 · expression evaluation**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Keep `num` and the previous `op`. When you hit an operator (or the end): `+` push num, `-` push -num, `*` push pop*num, `/` push pop/num. Then `op = c`, `num = 0`. Skip spaces.
</details>

---

## 6 · Maximal Rectangle · [`MaximalRectangle.java`](../good_to_practice/MaximalRectangle.java)

<details><summary>Hint 1 · Nudge</summary>

Fix a row as the **bottom** of the rectangle. Above each column, how many consecutive 1s stand on it?
</details>

<details><summary>Hint 2 · Approach</summary>

That's a histogram. Run Largest Rectangle in Histogram for every row. **K-4**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`h[c] = m[r][c] == '1' ? h[c] + 1 : 0`. Answer = max over rows of `largestRectangle(h)`.
</details>

---

## 7 · Basic Calculator · [`BasicCalculator.java`](../good_to_practice/BasicCalculator.java)

<details><summary>Hint 1 · Nudge</summary>

Only `+`, `-` and parentheses. Inside a parenthesis it's a fresh calculation. What must you remember when you enter one?
</details>

<details><summary>Hint 2 · Approach</summary>

The result so far and the sign in front of the parenthesis. Push both on `(`, combine on `)`. **K-6**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`result += sign * num` at each operator. `(`: push result, push sign, reset `result = 0, sign = 1`. `)`: finish current, `result = pop() * result + pop()`. Unary minus works because `result` starts at 0.
</details>
