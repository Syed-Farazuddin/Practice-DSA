# Day 25 · Hints · Two pointers & sliding window

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Valid Palindrome · [`Q1_ValidPalindrome.java`](../solve/day25/Q1_ValidPalindrome.java)

<details><summary>Hint 1 · Nudge</summary>

You could build a cleaned-up string and reverse it. Can you compare in place instead?
</details>

<details><summary>Hint 2 · Approach</summary>

One pointer at each end, moving inward, skipping non-alphanumeric chars. **W-1 · opposite-end pointers**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`Character.isLetterOrDigit`, compare with `Character.toLowerCase`. Skip loops must also check `l < r`.
</details>

---

## Q2 · Two Sum II · [`Q2_TwoSumIIInputArrayIsSorted.java`](../solve/day25/Q2_TwoSumIIInputArrayIsSorted.java)

<details><summary>Hint 1 · Nudge</summary>

The array is sorted. Take the smallest + largest. If the sum is too big, can the largest element ever be part of the answer?
</details>

<details><summary>Hint 2 · Approach</summary>

No, so drop it. Too small → drop the smallest. **W-1**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (l < r)`: equal → `{l + 1, r + 1}` (1-indexed!); less → `l++`; more → `r--`.
</details>

---

## Q3 · 3Sum · [`Q3_ThreeSum.java`](../solve/day25/Q3_ThreeSum.java)

<details><summary>Hint 1 · Nudge</summary>

If you fix the first number `a`, what problem is left for the other two?
</details>

<details><summary>Hint 2 · Approach</summary>

Two Sum II on the rest with target `-a`. Sort first. **W-2 · fix one + two pointers**. `O(n²)`.
</details>

<details><summary>Hint 3 · Almost there</summary>

Skip `i` if `nums[i] == nums[i-1]`. After finding a triple, move both pointers and skip equal values on the left (`while (l < r && nums[l] == nums[l-1]) l++`).
</details>

---

## Q4 · Longest Substring Without Repeating Characters · [`Q4_LongestSubstringWithoutRepeatingCharacters.java`](../solve/day25/Q4_LongestSubstringWithoutRepeatingCharacters.java)

<details><summary>Hint 1 · Nudge</summary>

Checking every substring is `O(n²)` or worse. If `s[l..r]` has a repeat, does any longer substring starting at `l` fix it?
</details>

<details><summary>Hint 2 · Approach</summary>

No, so move `l` forward instead. Expand `r`, shrink `l` while the window is invalid. **W-3 · variable window**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`int[128] count`. Add `s[r]`; `while (count[s[r]] > 1) count[s[l++]]--;`; `best = max(best, r - l + 1)`.
</details>

---

## Q5 · Longest Repeating Character Replacement · [`Q5_LongestRepeatingCharacterReplacement.java`](../solve/day25/Q5_LongestRepeatingCharacterReplacement.java)

<details><summary>Hint 1 · Nudge</summary>

For a given window, how many characters must you replace to make it all one letter?
</details>

<details><summary>Hint 2 · Approach</summary>

`length - (count of its most frequent letter)`. Valid while that's `<= k`. **W-4 · window validity with max frequency**.
</details>

<details><summary>Hint 3 · Almost there</summary>

Track `maxFreq` as you add chars. You don't need to decrease it when shrinking: a stale `maxFreq` never makes the answer too big (the window only grows when a real better one appears).
</details>

---

## Q6 · Minimum Window Substring · [`Q6_MinimumWindowSubstring.java`](../solve/day25/Q6_MinimumWindowSubstring.java)

<details><summary>Hint 1 · Nudge</summary>

Now you want the **shortest** valid window. Expand until it's valid; then what do you do to make it shorter?
</details>

<details><summary>Hint 2 · Approach</summary>

Shrink from the left **while** it's still valid, recording the best each time. **W-5 · minimum window**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`need[c]` from `t`, `missing = t.length()`. Add `s[r]`: if `need[c]-- > 0` then `missing--`. While `missing == 0`: record, then remove `s[l]`: `if (++need[s[l]] > 0) missing++; l++`.
</details>
