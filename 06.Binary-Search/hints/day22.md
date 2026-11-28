# Day 22 · Hints · Binary search

Open one hint at a time. 10 more minutes after each.

---

## Q1 · Binary Search · [`Q1_BinarySearch.java`](../solve/day22/Q1_BinarySearch.java)

<details><summary>Hint 1 · Nudge</summary>

Look at the middle element. After one comparison, which half can you throw away?
</details>

<details><summary>Hint 2 · Approach</summary>

Keep `[lo, hi]` where the target could still be; halve it each step. **S-1 · classic binary search**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`while (lo <= hi) { mid = lo + (hi - lo) / 2; equal → return; smaller → lo = mid + 1; else hi = mid - 1; } return -1;`
</details>

---

## Q2 · Find First and Last Position · [`Q2_FindFirstAndLastPositionOfElementInSortedArray.java`](../solve/day22/Q2_FindFirstAndLastPositionOfElementInSortedArray.java)

<details><summary>Hint 1 · Nudge</summary>

When you find the target, don't stop: there may be more copies to the left. What do you do with `hi` then?
</details>

<details><summary>Hint 2 · Approach</summary>

Search for the **first index where `nums[i] >= target`** (lower bound). Last position = lower bound of `target + 1` minus one. **S-2 · lower bound**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`lo = 0, hi = n; while (lo < hi) { mid; if (nums[mid] >= x) hi = mid; else lo = mid + 1; } return lo;`. If `first == n || nums[first] != target` → `[-1, -1]`.
</details>

---

## Q3 · Search in Rotated Sorted Array · [`Q3_SearchInRotatedSortedArray.java`](../solve/day22/Q3_SearchInRotatedSortedArray.java)

<details><summary>Hint 1 · Nudge</summary>

Cut a rotated array at `mid`. Can **both** halves be unsorted at the same time?
</details>

<details><summary>Hint 2 · Approach</summary>

No: at least one half is sorted. Check if the target is inside that sorted half's range; go there, otherwise go to the other half. **S-3 · rotated array**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`if (nums[lo] <= nums[mid])` left is sorted: `target in [nums[lo], nums[mid])` → `hi = mid - 1` else `lo = mid + 1`. Mirror for the right half. Note `<=` (when `lo == mid`).
</details>

---

## Q4 · Koko Eating Bananas · [`Q4_KokoEatingBananas.java`](../solve/day22/Q4_KokoEatingBananas.java)

<details><summary>Hint 1 · Nudge</summary>

If Koko can finish at speed `k`, can she finish at speed `k + 1`? What does that tell you about all the speeds?
</details>

<details><summary>Hint 2 · Approach</summary>

Feasibility is monotonic (no, no, ..., yes, yes). Binary search the smallest "yes" over speeds `1..max(piles)`. **S-4 · binary search on the answer**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`hours(k) = sum of ceil(p / k)` = `(p + k - 1) / k`, as `long`. Lower-bound loop: `hours(mid) <= h` → `hi = mid`, else `lo = mid + 1`.
</details>

---

## Q5 · Median of Two Sorted Arrays · [`Q5_MedianOfTwoSortedArrays.java`](../solve/day22/Q5_MedianOfTwoSortedArrays.java)

<details><summary>Hint 1 · Nudge</summary>

The median splits all numbers into a left half and a right half of equal size. If you take `i` elements from `A` for the left half, how many must come from `B`?
</details>

<details><summary>Hint 2 · Approach</summary>

`j = half - i`. Binary search `i` in the **smaller** array until the cut is valid: `A[i-1] <= B[j]` and `B[j-1] <= A[i]`. **S-5 · partition binary search**.
</details>

<details><summary>Hint 3 · Almost there</summary>

`half = (m + n + 1) / 2`. Missing neighbours = `±infinity`. `A[i-1] > B[j]` → `hi = i - 1`; else `lo = i + 1` when the other check fails. Odd total → `max(lefts)`; even → `(max(lefts) + min(rights)) / 2.0`.
</details>
