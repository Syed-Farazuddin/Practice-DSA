# Good to practice · Hints · Backtracking

Open one hint at a time. 10 more minutes after each.

---

## 1 · Combination Sum III · [`CombinationSumIII.java`](../good_to_practice/CombinationSumIII.java)

<details><summary>Hint 1 · Nudge</summary>

It's Combination Sum II on the fixed list `1..9`, with one extra stopping rule. Which?
</details>

<details><summary>Hint 2 · Approach</summary>

Stop at size `k`; keep the result only if the sum is exactly `n`. **B-4**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`dfs(start, remaining)`: `cur.size() == k` → add if `remaining == 0`, return. Loop `i = start..9`, break if `i > remaining`, recurse `i + 1`.
</details>

---

## 2 · Restore IP Addresses · [`RestoreIPAddresses.java`](../good_to_practice/RestoreIPAddresses.java)

<details><summary>Hint 1 · Nudge</summary>

An IP has exactly 4 parts of 1-3 digits. How many choices per level, and how many levels?
</details>

<details><summary>Hint 2 · Approach</summary>

4 levels, each takes 1, 2 or 3 digits. **B-6 · partition a string**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Valid part: `<= 255` and no leading zero unless it's `"0"`. Prune when the remaining chars can't fit (`> 3 * partsLeft` or `< partsLeft`).
</details>

---

## 3 · N-Queens II · [`NQueensII.java`](../good_to_practice/NQueensII.java)

<details><summary>Hint 1 · Nudge</summary>

Same as N-Queens, but you only count. What can you drop from your N-Queens code?
</details>

<details><summary>Hint 2 · Approach</summary>

The board. Keep only the 3 "used" sets. Try storing them as int bitmasks. **B-8**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`free = ~(cols | d1 | d2) & ((1<<n)-1)`; `bit = free & -free`; recurse with `cols|bit, (d1|bit)<<1, (d2|bit)>>1`.
</details>

---

## 4 · Word Break II · [`WordBreakII.java`](../good_to_practice/WordBreakII.java)

<details><summary>Hint 1 · Nudge</summary>

Plain backtracking on `"aaaa...b"` explodes. The sentences from index `i` onward don't depend on how you reached `i`. So?
</details>

<details><summary>Hint 2 · Approach</summary>

Cache them: `Map<Integer, List<String>>` start → all sentences of `s[start..]`. **B-12 · backtracking + memo**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(n) = [""]`. For each dictionary word matching at `start`, for each sentence `rest` in `f(start + len)`: `rest.isEmpty() ? word : word + " " + rest`.
</details>

---

## 5 · Expression Add Operators · [`ExpressionAddOperators.java`](../good_to_practice/ExpressionAddOperators.java)

<details><summary>Hint 1 · Nudge</summary>

`+` and `-` are easy to evaluate as you go. `*` binds tighter, so it changes the **last** number you added. What do you need to remember to fix that?
</details>

<details><summary>Hint 2 · Approach</summary>

Carry `value` and `last` (the last signed operand). On `*`: `value - last + last * cur`, new last = `last * cur`. **B-11 · expression building**.
</details>

<details><summary>Hint 3 · Almost there</summary>

At each position try every next number `num[pos..i]` (no leading zeros: break if `num[pos] == '0'` and `i > pos`). First number has no operator. Use `long`.
</details>

---

## 6 · Remove Invalid Parentheses · [`RemoveInvalidParentheses.java`](../good_to_practice/RemoveInvalidParentheses.java)

<details><summary>Hint 1 · Nudge</summary>

Before searching, can you compute **how many** `(` and how many `)` must be removed?
</details>

<details><summary>Hint 2 · Approach</summary>

One scan: unmatched `)` → `rightRemove++`; leftover open count → `leftRemove`. Then backtrack removing exactly those. **B-9-style pruning**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Skip removing a char equal to the previous char at the same level (avoids duplicate results). Validate at the leaf; collect in a `Set` if unsure.
</details>
