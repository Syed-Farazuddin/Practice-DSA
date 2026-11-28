# Approaches · Sliding Window & Two Pointers

Deep explanations: [`09.Sliding-Window-Two-Pointers/study/`](../09.Sliding-Window-Two-Pointers/study/).

---

## W-1 · Opposite-end pointers

**Spot it:** sorted array + pair with a sum; palindrome check; reversing in place.

**Idea:** `l = 0, r = n - 1`; the comparison tells you which side can be discarded.

**Used in:** [Valid Palindrome](../09.Sliding-Window-Two-Pointers/solve/day25/Q1_ValidPalindrome.java) · [Two Sum II](../09.Sliding-Window-Two-Pointers/solve/day25/Q2_TwoSumIIInputArrayIsSorted.java)
**Study:** `01-two-pointers.md` · "Type 1 · Opposite ends"

---

## W-2 · Sort, fix one, two pointers

**Spot it:** 3Sum / 4Sum / closest triple.

**Idea:** sort; for each `i` (skipping duplicates) run W-1 on the rest. `O(n²)`.

**Used in:** [3Sum](../09.Sliding-Window-Two-Pointers/solve/day25/Q3_ThreeSum.java)
**Study:** `01-two-pointers.md` · "Type 1 · Opposite ends"

---

## W-3 · Variable window (longest valid)

**Spot it:** "longest substring/subarray such that ...", condition can be fixed by shrinking from the left, non-negative values.

```java
for (int l = 0, r = 0; r < n; r++) {
    add(s[r]);
    while (invalid()) remove(s[l++]);
    best = Math.max(best, r - l + 1);
}
```

**Used in:** [Longest Substring Without Repeating](../09.Sliding-Window-Two-Pointers/solve/day25/Q4_LongestSubstringWithoutRepeatingCharacters.java) · [Fruit Into Baskets](../09.Sliding-Window-Two-Pointers/good_to_practice/FruitIntoBaskets.java)
**Study:** `02-sliding-window.md` · "Variable-size window: the master template"

---

## W-4 · Window validity via max frequency

**Spot it:** "replace at most k characters to make all equal".

**Idea:** valid while `windowLength - maxFreq <= k`; `maxFreq` never needs to decrease.

**Used in:** [Longest Repeating Character Replacement](../09.Sliding-Window-Two-Pointers/solve/day25/Q5_LongestRepeatingCharacterReplacement.java)
**Study:** `02-sliding-window.md` · "Variable-size window"

---

## W-5 · Minimum window (shrink while valid)

**Spot it:** "smallest substring/subarray that contains / reaches ...".

**Idea:** expand until valid; then shrink **while** valid, recording the best at each step.

**Used in:** [Minimum Window Substring](../09.Sliding-Window-Two-Pointers/solve/day25/Q6_MinimumWindowSubstring.java)
**Study:** `02-sliding-window.md` · "Variable-size window"

---

## W-6 · Fixed-size window

**Spot it:** "every window of size k", anagram/permutation of a pattern inside a string.

**Idea:** add the new right element, remove the element that falls out at `r - k`.

**Used in:** [Permutation in String](../09.Sliding-Window-Two-Pointers/good_to_practice/PermutationInString.java)
**Study:** `02-sliding-window.md` · "Fixed-size window (size k)"

---

## W-7 · "At most K" trick

**Spot it:** count subarrays with **exactly** K distinct / K odd numbers.

**Idea:** `exactly(K) = atMost(K) - atMost(K - 1)`; in `atMost`, add `r - l + 1` per step.

**Used in:** [Subarrays with K Different Integers](../09.Sliding-Window-Two-Pointers/good_to_practice/SubarraysWithKDifferentIntegers.java)
**Study:** `02-sliding-window.md` · "Counting subarrays: the \"at most K\" trick"

---

## W-8 · Monotonic deque

**Spot it:** max/min of every sliding window.

**Idea:** deque of indexes with decreasing values; drop the back when a bigger value arrives, drop the front when it leaves the window.

**Used in:** [Sliding Window Maximum](../09.Sliding-Window-Two-Pointers/good_to_practice/SlidingWindowMaximum.java)
**Study:** `02-sliding-window.md` · "Monotonic deque: Sliding Window Maximum"

---

## W-9 · Greedy pointer move

**Spot it:** two walls/lines and the answer depends on the **shorter** one (container, trapped water).

**Idea:** move the pointer on the shorter / smaller-max side; it can't be improved by keeping it.

**Used in:** [Trapping Rain Water](../07.Stack/solve/day23/Q5_TrappingRainWater.java) · [Container With Most Water](../09.Sliding-Window-Two-Pointers/good_to_practice/ContainerWithMostWater.java)
**Study:** `01-two-pointers.md` · "Type 1 · Opposite ends", `07.Stack/study` · "Trapping Rain Water"

---

**When sliding window does NOT work:** negative numbers in a sum condition (shrinking doesn't fix it) → use prefix sums + HashMap (A-6). See `02-sliding-window.md` · "When sliding window does NOT work".
