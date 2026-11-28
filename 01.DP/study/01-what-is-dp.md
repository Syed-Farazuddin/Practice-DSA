# What is Dynamic Programming?

**Dynamic programming (DP)** = recursion + remembering answers to subproblems you've already solved.

A problem can be solved with DP when it has both of these properties:

| Property | Meaning | Example |
|---|---|---|
| **Optimal substructure** | The best answer for the big problem is built from the best answers of smaller problems | Cheapest way to reach stair `i` = cheapest way to reach `i-1` or `i-2`, plus the last jump |
| **Overlapping subproblems** | The same smaller problem is solved again and again by plain recursion | `fib(5)` calls `fib(3)` twice, `fib(2)` three times |

If subproblems don't overlap (e.g. merge sort), it's plain **divide and conquer**, not DP.

## How to recognise a DP problem

Look for these phrases:

- "**count** the number of ways"
- "**minimum / maximum** cost, profit, length, sum"
- "**is it possible** to ..." (true/false)
- "longest / shortest ... **subsequence**" (not substring: substring is often a sliding window)
- You make a **choice at every step** (take / skip, go left / right, cut here / there) and the choices affect the future

If a greedy choice ("always take the biggest") obviously works, you don't need DP. If you can find a counter-example to the greedy rule, it's usually DP.

> Coin change with coins `[1, 3, 4]`, amount `6`: greedy picks `4 + 1 + 1` = 3 coins, but `3 + 3` = 2 coins. Greedy fails → DP.

## The vocabulary

| Term | Meaning |
|---|---|
| **State** | The parameters that fully describe a subproblem, e.g. `f(i)` = answer for the first `i` items, `f(i, j)` = answer for cell `(i, j)` |
| **Transition / recurrence** | How a state is computed from smaller states, e.g. `f(i) = f(i-1) + f(i-2)` |
| **Base case** | The smallest states whose answer you know directly, e.g. `f(0) = 1` |
| **Answer** | Which state holds the final result, e.g. `f(n-1)` or `max over all f(i)` |

Writing the **state** in one sentence is 80% of solving a DP problem:

> `dp[i][j]` = the length of the longest common subsequence of `text1[0..i]` and `text2[0..j]`.

## The 4 ways to write a DP solution

| # | Name | Direction | What it is |
|---|---|---|---|
| 1 | **Recursion** | top-down | Brute force. Try every choice. Exponential time. |
| 2 | **Memoization** | top-down | Recursion + a cache (`dp[]` array or `HashMap`). Each state is solved once. |
| 3 | **Tabulation** | bottom-up | Fill a `dp[]` table with loops, from the base cases up. No recursion, no stack overflow. |
| 4 | **Space optimization** | bottom-up | Tabulation, but keep only the rows/values the next step needs (e.g. two variables instead of an array). |

You always go in this order: 1 → 2 → 3 → 4. Each step is a mechanical change of the previous one. See [`02-recursion-to-space-optimized.md`](02-recursion-to-space-optimized.md).

In an interview: explain the recursion, write memoization (fastest to get right), then mention or write tabulation and space optimization if asked "can you do better on space?".

## The 5-step recipe for any DP problem

1. **Define the state**: what does `f(i)` (or `f(i, j)`) mean? Write it as a sentence.
2. **Find the choices** at that state: take or skip, which direction to move, where to cut.
3. **Write the recurrence**: `f(state) = best of f(smaller states) over all choices`.
4. **Base cases**: where does the recursion stop? Also: what is returned for invalid states (out of bounds → `0`, `-infinity`, `+infinity`, `false`)?
5. **Answer**: which state gives the final answer?

Then convert: recursion → memo → tabulation → space.

## Complexity

**Time = number of states × work per state.**

| Problem | States | Work per state | Time |
|---|---|---|---|
| Climbing Stairs | `n` | O(1) | O(n) |
| Frog Jump with K | `n` | O(k) | O(n·k) |
| Unique Paths | `m·n` | O(1) | O(m·n) |
| LCS | `n·m` | O(1) | O(n·m) |
| Burst Balloons | `n²` | O(n) | O(n³) |
| Bitmask DP | `2ⁿ·n` | O(n) | O(2ⁿ·n²) |

**Space** = size of the dp table (+ recursion stack depth for memoization). Space optimization usually removes one dimension.

## Common mistakes

- **Wrong base case for invalid states.** For a `min` problem, an invalid path must return a *huge* value (`Integer.MAX_VALUE / 2` or `1e9`), not 0, or it will be chosen. Use `/ 2` to avoid overflow when you add to it.
- **Memo initialised to 0** when 0 is a valid answer. Fill with `-1` (`Arrays.fill(dp, -1)`), or use `Integer[]` / `Boolean[]` where `null` means "not computed".
- **Loop order in tabulation is wrong**: a state must be computed *after* every state it depends on.
- **`int` overflow** in counting problems: use `long` or apply the modulo at every addition.
