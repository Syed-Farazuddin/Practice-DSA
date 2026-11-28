# Two Pointers

Two indexes move through the data so that together they visit O(n) positions instead of checking all O(n²) pairs.

## Type 1 · Opposite ends (sorted data, or symmetric checks)

```java
int lo = 0, hi = n - 1;
while (lo < hi) {
    int sum = nums[lo] + nums[hi];
    if (sum == target) return new int[] {lo, hi};
    if (sum < target) lo++;        // need bigger → move the small end up
    else hi--;                     // need smaller → move the big end down
}
```

**Why it's correct:** if `nums[lo] + nums[hi] < target`, then `nums[lo]` paired with anything ≤ `nums[hi]` is also too
small, so `lo` can be discarded safely.

| Problem | Rule |
|---|---|
| Two Sum II (sorted) | as above |
| Valid Palindrome | compare `s[lo]`, `s[hi]`; skip non-alphanumerics |
| Container With Most Water | area = `min(h[lo], h[hi]) · (hi - lo)`; move the **shorter** line (moving the taller can't help) |
| Trapping Rain Water | move the side with the smaller running max |
| 3Sum | sort; fix `i`; two pointers on `i+1..n-1`; skip duplicates for `i`, `lo` and `hi` |
| 4Sum | two nested fixed indexes + two pointers. Use `long` for the sum |

### 3Sum duplicate skipping

```java
Arrays.sort(nums);
for (int i = 0; i < n - 2; i++) {
    if (i > 0 && nums[i] == nums[i - 1]) continue;              // same first number
    int lo = i + 1, hi = n - 1;
    while (lo < hi) {
        int sum = nums[i] + nums[lo] + nums[hi];
        if (sum < 0) lo++;
        else if (sum > 0) hi--;
        else {
            out.add(List.of(nums[i], nums[lo], nums[hi]));
            while (lo < hi && nums[lo] == nums[lo + 1]) lo++;    // skip equal seconds
            while (lo < hi && nums[hi] == nums[hi - 1]) hi--;    // skip equal thirds
            lo++; hi--;
        }
    }
}
```

## Type 2 · Same direction (read / write pointers)

A **write** pointer marks where the next kept element goes; a **read** pointer scans everything.

```java
int write = 0;
for (int read = 0; read < n; read++)
    if (keep(nums[read])) nums[write++] = nums[read];
return write;                    // new length
```

Remove Duplicates from Sorted Array, Move Zeroes, Remove Element, Sort Colors (three pointers: Dutch national flag).

## Type 3 · Two sequences

One pointer per array/string, advancing the one that's "behind": merging sorted arrays, Is Subsequence,
Interval List Intersections, comparing version numbers.

## Type 4 · Fast and slow

Linked list middle and cycle detection (see `08.Linked-List`), and Find the Duplicate Number (treat values as `next` pointers).
