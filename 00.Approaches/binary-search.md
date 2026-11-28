# Approaches · Binary Search

Deep explanations: [`06.Binary-Search/study/01-binary-search.md`](../06.Binary-Search/study/01-binary-search.md).

**The one template to rely on** (first index where `ok(i)` becomes true; `ok` must be false...false, true...true):

```java
int lo = LOW, hi = HIGH;            // answer is in [lo, hi]
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (ok(mid)) hi = mid; else lo = mid + 1;
}
return lo;
```

---

## S-1 · Classic binary search (exact value)

**Spot it:** sorted array, find a value.

**Used in:** [Binary Search](../06.Binary-Search/solve/day22/Q1_BinarySearch.java)
**Study:** "Template 1 · Find an exact value"

---

## S-2 · Lower / upper bound

**Spot it:** first/last occurrence, insert position, count of elements `< x`.

**Idea:** the template with `ok(i) = nums[i] >= x`; last = lowerBound(x + 1) - 1.

**Used in:** [First and Last Position](../06.Binary-Search/solve/day22/Q2_FindFirstAndLastPositionOfElementInSortedArray.java) · [LIS](../01.DP/solve/day05/Q4_LongestIncreasingSubsequence.java) (fast version)
**Study:** "Template 2 · lower bound"

---

## S-3 · Rotated sorted array

**Spot it:** "sorted then rotated", find a value or the minimum.

**Idea:** one half around `mid` is always sorted; decide using that half's range (or compare `nums[mid]` with `nums[hi]` for the minimum).

**Used in:** [Search in Rotated Sorted Array](../06.Binary-Search/solve/day22/Q3_SearchInRotatedSortedArray.java) · [Find Minimum in Rotated Sorted Array](../06.Binary-Search/good_to_practice/FindMinimumInRotatedSortedArray.java)
**Study:** "Rotated sorted arrays"

---

## S-4 · Binary search on the answer

**Spot it:** "minimum speed / capacity / largest sum such that it's possible", "minimize the maximum", answer range is large and checking one candidate is easy.

**Idea:** write `feasible(x)` (usually greedy, `O(n)`), confirm it's monotonic, then lower-bound over `x`.

**Used in:** [Koko Eating Bananas](../06.Binary-Search/solve/day22/Q4_KokoEatingBananas.java) · [Capacity To Ship Packages](../06.Binary-Search/good_to_practice/CapacityToShipPackagesWithinDDays.java) · [Split Array Largest Sum](../06.Binary-Search/good_to_practice/SplitArrayLargestSum.java) · [Path With Minimum Effort](../02.Graphs/solve/day11/Q3_PathWithMinimumEffort.java) (alt.)
**Study:** "Binary search on the answer"

---

## S-5 · Binary search a partition

**Spot it:** median / kth element of two sorted arrays in `O(log(min(m, n)))`.

**Idea:** search how many elements `i` the smaller array puts in the left half; `j = half - i`; fix by comparing cross neighbours.

**Used in:** [Median of Two Sorted Arrays](../06.Binary-Search/solve/day22/Q5_MedianOfTwoSortedArrays.java)
**Study:** "Median of Two Sorted Arrays (the hard one)"

---

## S-6 · Binary search on value + counting

**Spot it:** kth smallest in a structure you can't index directly (sorted matrix, multiplication table, pair distances).

**Idea:** search the value `x`; count how many elements are `<= x`; smallest `x` with count `>= k`.

**Used in:** [Kth Smallest Element in a Sorted Matrix](../06.Binary-Search/good_to_practice/KthSmallestElementInASortedMatrix.java)
**Study:** "Binary search on the answer"

---

## S-7 · Binary search on a slope

**Spot it:** unsorted array but a local property tells you which side has an answer (peak, mountain).

**Idea:** move toward the higher neighbour.

**Used in:** [Find Peak Element](../06.Binary-Search/good_to_practice/FindPeakElement.java)
**Study:** "Template 2"
