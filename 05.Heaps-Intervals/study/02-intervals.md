# Interval Problems

An interval is `[start, end]`. Two intervals `a` and `b` **overlap** when `a.start <= b.end && b.start <= a.end`
(use `<` instead of `<=` if touching intervals don't count as overlapping; read the problem!).

Almost every interval problem starts with **sorting**:

| Sort by | When |
|---|---|
| **start** | Merging, inserting, "covering" questions |
| **end** | Greedy "keep as many as possible" (activity selection): Non-overlapping Intervals, Minimum Arrows to Burst Balloons |

```java
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));   // by start
```

## Merge Intervals

```java
int[][] merge(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    List<int[]> out = new ArrayList<>();
    for (int[] cur : intervals) {
        if (out.isEmpty() || out.get(out.size() - 1)[1] < cur[0]) {
            out.add(cur);                                   // no overlap: start a new interval
        } else {
            int[] last = out.get(out.size() - 1);
            last[1] = Math.max(last[1], cur[1]);            // overlap: extend
        }
    }
    return out.toArray(new int[0][]);
}
```

## Insert Interval (input already sorted)

Three phases, O(n):
1. Copy every interval that **ends before** the new one starts.
2. **Merge** every interval that overlaps the new one (`start = min`, `end = max`).
3. Copy the rest.

## Non-overlapping Intervals (minimum removals)

Greedy: sort by **end**, keep an interval whenever it starts at or after the last kept end. Removals = `n - kept`.
Keeping the interval that ends earliest leaves the most room for the rest.

## Meeting Rooms II (how many rooms / max overlap)

Option A, min-heap of end times: sort by start; for each meeting, free the room whose meeting ended earliest if it's
finished (`heap.peek() <= start`); push this meeting's end. Answer = the heap's maximum size.

Option B, **line sweep**: `+1` at every start, `-1` at every end; sort the events (ends before starts at the same time
if touching doesn't overlap); the running maximum is the answer.

```java
int[] starts = ..., ends = ...;                  // sort both separately
Arrays.sort(starts); Arrays.sort(ends);
int rooms = 0, best = 0, j = 0;
for (int i = 0; i < starts.length; i++) {
    while (ends[j] <= starts[i]) { j++; rooms--; }
    rooms++;
    best = Math.max(best, rooms);
}
```

## More interval questions

| Problem | Idea |
|---|---|
| Interval List Intersections | Two pointers; overlap = `[max(starts), min(ends)]`; advance the one that ends first |
| Minimum Arrows to Burst Balloons | Sort by end; shoot at the end of the first; skip balloons covering that point |
| Employee Free Time | Merge all intervals, then the gaps between them |
| Car Pooling / My Calendar | Line sweep with a `TreeMap<time, delta>` or a difference array |
