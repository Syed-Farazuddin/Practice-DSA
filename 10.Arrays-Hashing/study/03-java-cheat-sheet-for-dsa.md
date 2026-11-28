# Java Cheat Sheet for DSA

## Arrays

```java
int[] a = new int[n];                         // zeros
int[][] grid = new int[rows][cols];
Arrays.fill(a, -1);
Arrays.sort(a);                               // ascending, O(n log n)
Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));
Integer[] boxed = {3, 1, 2};
Arrays.sort(boxed, Collections.reverseOrder()); // descending needs boxed Integer[]
int[] copy = Arrays.copyOf(a, a.length);
int[] part = Arrays.copyOfRange(a, from, to);   // to is exclusive
Arrays.equals(a, b); Arrays.deepEquals(m1, m2);
Arrays.toString(a); Arrays.deepToString(grid);
int max = Arrays.stream(a).max().getAsInt();
int sum = Arrays.stream(a).sum();
```

## Strings

```java
s.length(); s.charAt(i); s.substring(i, j);   // j exclusive
s.toCharArray(); new String(chars); String.valueOf(chars);
s.indexOf("x"); s.contains("x"); s.startsWith("ab");
s.split(","); String.join(",", list);
s.equals(t);                                  // never == for strings
s.toLowerCase(); s.trim(); s.isEmpty();
Character.isDigit(c); Character.isLetterOrDigit(c); Character.toLowerCase(c);
int d = c - '0';  int idx = c - 'a';  char ch = (char) ('a' + idx);

StringBuilder sb = new StringBuilder();
sb.append(x); sb.insert(0, x); sb.reverse(); sb.deleteCharAt(sb.length() - 1); sb.toString();
```

## List

```java
List<Integer> list = new ArrayList<>();
list.add(x); list.add(0, x); list.get(i); list.set(i, x);
list.remove(list.size() - 1);                 // by INDEX
list.remove(Integer.valueOf(7));              // by VALUE (careful!)
list.contains(x); list.size(); Collections.sort(list); Collections.reverse(list);
List<Integer> fixed = List.of(1, 2, 3);       // immutable
new ArrayList<>(other);                       // copy (backtracking snapshots!)
```

## Map

```java
Map<String, Integer> map = new HashMap<>();
map.put(k, v); map.get(k); map.getOrDefault(k, 0);
map.containsKey(k); map.remove(k); map.size();
map.merge(k, 1, Integer::sum);                // count++
map.computeIfAbsent(k, x -> new ArrayList<>()).add(v);   // group
for (Map.Entry<String, Integer> e : map.entrySet()) { e.getKey(); e.getValue(); }

TreeMap<Integer, Integer> tm = new TreeMap<>(); // sorted keys, O(log n)
tm.firstKey(); tm.lastKey(); tm.floorKey(x); tm.ceilingKey(x); tm.lowerKey(x); tm.higherKey(x);
tm.headMap(x); tm.tailMap(x); tm.pollFirstEntry();
```

## Set

```java
Set<Integer> set = new HashSet<>();
set.add(x);          // returns false if it was already there
set.contains(x); set.remove(x);
TreeSet<Integer> ts = new TreeSet<>(); ts.floor(x); ts.ceiling(x); ts.first(); ts.last();
```

## Stack, Queue, Deque

```java
Deque<Integer> stack = new ArrayDeque<>();    // stack.push(x); stack.pop(); stack.peek();
Queue<Integer> queue = new ArrayDeque<>();    // queue.offer(x); queue.poll(); queue.peek();
Deque<Integer> dq = new ArrayDeque<>();       // addFirst, addLast, pollFirst, pollLast, peekFirst, peekLast
// ArrayDeque does NOT allow null. Use LinkedList if you need to queue nulls (tree BFS with nulls).
```

## PriorityQueue

```java
PriorityQueue<Integer> min = new PriorityQueue<>();
PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
pq.offer(x); pq.poll(); pq.peek(); pq.size();
```

## Numbers

```java
Integer.MAX_VALUE  // 2,147,483,647 (~2.1e9)
Long.MAX_VALUE     // ~9.2e18
int INF = (int) 1e9;                    // safe "infinity": INF + INF still fits in an int
long product = (long) a * b;            // cast BEFORE multiplying
int mid = lo + (hi - lo) / 2;           // no overflow
int MOD = 1_000_000_007;
Math.max, Math.min, Math.abs, Math.floorMod(a, b) /* non-negative modulo */, Math.pow (returns double)
Integer.parseInt("42"); Integer.toBinaryString(x); Integer.bitCount(x);
```

## Comparing objects

```java
Integer a = 1000, b = 1000;
a == b;          // FALSE: compares references for values outside -128..127
a.equals(b);     // true
```

## Records (Java 16+) for small tuples

```java
record Point(int r, int c) {}           // equals/hashCode for free → works as a HashMap/HashSet key
Set<Point> seen = new HashSet<>();
seen.add(new Point(1, 2));
```
