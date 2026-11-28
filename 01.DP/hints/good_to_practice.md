# Good to practice · Hints · DP

Open one hint at a time. 10 more minutes after each.

---

## 1 · Matrix Chain Multiplication · [`MatrixChainMultiplication.java`](../good_to_practice/MatrixChainMultiplication.java)

<details><summary>Hint 1 · Nudge</summary>

Whatever order you use, there is one **last** multiplication. It splits the chain into a left part and a right part.
</details>

<details><summary>Hint 2 · Approach</summary>

Try every split point `k`; both sides are smaller copies of the same problem. **DP-9 · interval DP**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Matrix `i` is `arr[i-1] x arr[i]`. `f(i, j) = min over k in [i, j) of f(i, k) + f(k+1, j) + arr[i-1]*arr[k]*arr[j]`,
`f(i, i) = 0`. Tabulate `i` from `n-1` down, `j` from `i+1` up.
</details>

---

## 2 · Longest Increasing Path in a Matrix · [`LongestIncreasingPathInAMatrix.java`](../good_to_practice/LongestIncreasingPathInAMatrix.java)

<details><summary>Hint 1 · Nudge</summary>

DFS from every cell is too slow. But does the longest path starting at cell `(i, j)` depend on how you got there?
</details>

<details><summary>Hint 2 · Approach</summary>

No, so cache it. And because the path strictly increases, you can never come back to a cell: no visited set needed.
**DP-13 · DFS + memo on a DAG**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i, j) = 1 + max over 4 neighbours with a bigger value of f(neighbour)`. Memo in `int[m][n]` (0 = not computed).
Answer = max over all cells. `O(m·n)`.
</details>

---

## 3 · Cherry Pickup II · [`CherryPickupII.java`](../good_to_practice/CherryPickupII.java)

<details><summary>Hint 1 · Nudge</summary>

Two robots, both move down one row per step. So at any moment they're on the **same row**. What's the minimum info
that describes the situation?
</details>

<details><summary>Hint 2 · Approach</summary>

`(row, col1, col2)`. Each step: 3 moves × 3 moves = 9 combinations. **DP-14 · two walkers moving together**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(r, c1, c2) = cherries(r, c1, c2) + max over 9 moves of f(r+1, c1', c2')`. Count once if `c1 == c2`.
Out of grid → `-INF`. Last row: just the cherries. Tabulate with two 2D layers.
</details>

---

## 4 · Best Time to Buy and Sell Stock IV · [`BestTimeToBuyAndSellStockIV.java`](../good_to_practice/BestTimeToBuyAndSellStockIV.java)

<details><summary>Hint 1 · Nudge</summary>

Take Stock II's `(day, holding)` state. What extra thing do you need to track now?
</details>

<details><summary>Hint 2 · Approach</summary>

How many transactions you have left. **DP-6 · state machine**, 3D state `(day, holding, cap)`.
</details>

<details><summary>Hint 3 · Almost there</summary>

Selling uses one transaction: `sell → f(d+1, 0, cap-1)`. Base: `cap == 0` or `d == n` → 0. If `k >= n/2` it's
unlimited, same as Stock II.
</details>

---

## 5 · Strange Printer · [`StrangePrinter.java`](../good_to_practice/StrangePrinter.java)

<details><summary>Hint 1 · Nudge</summary>

The first character `s[i]` has to be printed by some turn. That turn could also cover other positions with the
same character. Which ones?
</details>

<details><summary>Hint 2 · Approach</summary>

Default: print `s[i]` alone, `1 + f(i+1, j)`. Better: if `s[k] == s[i]`, print them in one turn and solve the middle
separately. **DP-9 · interval DP**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`f(i, j) = min(1 + f(i+1, j), min over k in (i, j] with s[k]==s[i] of f(i+1, k-1) + f(k, j))`. `f(i, i) = 1`,
empty range = 0. Optional: first collapse runs like `"aaa"` → `"a"`.
</details>

---

## 6 · Minimum XOR Sum of Two Arrays · [`MinimumXORSumOfTwoArrays.java`](../good_to_practice/MinimumXORSumOfTwoArrays.java)

<details><summary>Hint 1 · Nudge</summary>

`n <= 14`. You're pairing `nums1[i]` with some unused element of `nums2`. What do you need to remember about the
past?
</details>

<details><summary>Hint 2 · Approach</summary>

Only **which** `nums2` elements are used, not the order. That's a bitmask. **DP-11 · bitmask DP (assignment)**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`i = Integer.bitCount(mask)` is the next `nums1` index. `dp[mask | 1<<j] = min(.., dp[mask] + (nums1[i] ^ nums2[j]))`
for unused `j`. Answer = `dp[(1<<n) - 1]`.
</details>

---

## 7 · Number of Digit One · [`NumberOfDigitOne.java`](../good_to_practice/NumberOfDigitOne.java)

<details><summary>Hint 1 · Nudge</summary>

Don't count number by number. Count, for each digit **position** (ones, tens, hundreds...), how many numbers from
1 to `n` have a 1 there.
</details>

<details><summary>Hint 2 · Approach</summary>

Split `n` around the position: `high`, `cur`, `low`. The count depends on whether `cur` is 0, 1 or more.
**DP-12 · digit DP** (or this direct counting formula).
</details>

<details><summary>Hint 3 · Almost there</summary>

For `p = 1, 10, 100...`: `high = n / (p*10)`, `cur = (n / p) % 10`, `low = n % p`.
`cur == 0 → high*p`; `cur == 1 → high*p + low + 1`; `cur > 1 → (high+1)*p`. Use `long` for `p`.
</details>
