package common;

import java.util.*;
import java.util.function.Supplier;

/**
 * Tiny test runner used by every question file.
 *
 * Each check runs your code, compares the answer and prints PASS (green) or FAIL (red).
 * Plain text, not emoji: IntelliJ's console on Linux can't draw color emoji and shows them as blanks.
 * An exception in your code is reported as FAIL for that case only; the other cases still run.
 */
public final class Check {

    static int passed; // package-private: Judge adds its results here too, so summary() counts both
    static int failed;
    static final List<String> failedNames = new ArrayList<>(); // listed again by summary()

    /** ANSI colors work in IntelliJ's Run window and in terminals. Set the env var NO_COLOR=1 to turn them off. */
    static final boolean COLOR = System.getenv("NO_COLOR") == null;

    static String green(String s) {
        return COLOR ? "\u001B[32m" + s + "\u001B[0m" : s;
    }

    static String red(String s) {
        return COLOR ? "\u001B[31m" + s + "\u001B[0m" : s;
    }

    static final String PASS = green("PASS");
    static final String FAIL = red("FAIL");

    static String section = ""; // current "— Step 2 · Memoization —" header, so the summary can say where a case failed

    /** Prints a header like "— Step 2 · Memoization —" above the next group of checks. */
    public static void section(String title) {
        section = title;
        System.out.println("\n— " + title + " —");
    }

    /** Counts a failure and prints its FAIL line. */
    static void recordFail(String name) {
        failed++;
        failedNames.add(section.isEmpty() ? name : section + "  →  " + name);
        System.out.println(FAIL + "  " + name);
    }

    private Check() {}

    /** Exact comparison. Works for numbers, booleans, strings, lists and arrays (int[], int[][], char[][], ...). */
    public static void check(Supplier<?> actual, Object expected, String name) {
        run(actual, name, got -> same(got, expected), expected);
    }

    /** For double answers (medians, averages): equal within 1e-5. */
    public static void checkClose(Supplier<? extends Number> actual, double expected, String name) {
        run(actual, name, got -> got != null && Math.abs(((Number) got).doubleValue() - expected) < 1e-5, expected);
    }

    /** The order of the items in the answer doesn't matter. e.g. permutations, list of words. */
    public static void checkUnordered(Supplier<? extends Collection<?>> actual, Collection<?> expected, String name) {
        run(actual, name, got -> got != null && sortedStrings((Collection<?>) got).equals(sortedStrings(expected)), expected);
    }

    /** Neither the order of the lists nor the order inside each list matters. e.g. subsets, combination sums. */
    public static void checkUnorderedDeep(Supplier<? extends Collection<? extends Collection<?>>> actual,
                                          Collection<? extends Collection<?>> expected, String name) {
        run(actual, name, got -> got != null && deepSorted((Collection<?>) got).equals(deepSorted(expected)), expected);
    }

    /** int[] answer where the order of the numbers doesn't matter. e.g. Top K Frequent, Two Sum indices. */
    public static void checkUnorderedArray(Supplier<int[]> actual, int[] expected, String name) {
        run(actual, name, got -> {
            if (got == null) return false;
            int[] a = ((int[]) got).clone(), b = expected.clone();
            Arrays.sort(a);
            Arrays.sort(b);
            return Arrays.equals(a, b);
        }, expected);
    }

    /** Prints the score. Call it at the end of main. */
    public static void summary() {
        int total = passed + failed;
        System.out.println();
        if (failed == 0 && total > 0) {
            System.out.println(green("ALL PASSED " + passed + "/" + total + ". Solved! Tick it off in PLAN.md."));
        } else {
            System.out.println(red(failed + " FAILED") + ", " + passed + "/" + total + " passed. Keep going.");
            System.out.println("Failed cases:");
            for (String n : failedNames) System.out.println("  " + FAIL + "  " + n);
        }
        passed = 0;
        failed = 0;
        failedNames.clear();
        section = "";
    }

    // ---------------------------------------------------------------- builders for test inputs

    /** Mutable list, safe to sort or modify inside your solution. */
    @SafeVarargs
    public static <T> List<T> list(T... items) {
        return new ArrayList<>(Arrays.asList(items));
    }

    /** int[][] → mutable List<List<Integer>>. */
    public static List<List<Integer>> lists(int[][] rows) {
        List<List<Integer>> out = new ArrayList<>();
        for (int[] row : rows) {
            List<Integer> r = new ArrayList<>();
            for (int v : row) r.add(v);
            out.add(r);
        }
        return out;
    }

    /** String[][] → mutable List<List<String>>. */
    public static List<List<String>> strLists(String[][] rows) {
        List<List<String>> out = new ArrayList<>();
        for (String[] row : rows) out.add(new ArrayList<>(Arrays.asList(row)));
        return out;
    }

    /** Builds a char grid from strings: grid("XOX", "OXO"). */
    public static char[][] grid(String... rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
    }

    /** from, from+1, ..., to-1. Handy for big test inputs: range(1, 1001) is 1..1000. */
    public static int[] range(int from, int to) {
        int[] a = new int[Math.max(0, to - from)];
        for (int i = 0; i < a.length; i++) a[i] = from + i;
        return a;
    }

    /** 0, 1, ..., n-1 rotated left by k: rotated(5, 2) is {2, 3, 4, 0, 1}. */
    public static int[] rotated(int n, int k) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = (i + k) % n;
        return a;
    }

    /** n copies of value. */
    public static int[] filled(int n, int value) {
        int[] a = new int[n];
        Arrays.fill(a, value);
        return a;
    }

    /** n pseudo-random ints in [lo, hi], always the same for the same seed (so expected answers are fixed). */
    public static int[] rand(int n, int lo, int hi, int seed) {
        int[] a = new int[n];
        long x = seed;
        for (int i = 0; i < n; i++) {
            x = (x * 1103515245L + 12345L) & 0x7fffffffL;
            a[i] = lo + (int) (x % (hi - lo + 1L));
        }
        return a;
    }

    /** rows x cols grid filled row by row with rand(rows * cols, lo, hi, seed). */
    public static int[][] randGrid(int rows, int cols, int lo, int hi, int seed) {
        int[] flat = rand(rows * cols, lo, hi, seed);
        int[][] g = new int[rows][cols];
        for (int i = 0; i < rows; i++) System.arraycopy(flat, i * cols, g[i], 0, cols);
        return g;
    }

    /** rows x cols grid where every cell is value. */
    public static int[][] filledGrid(int rows, int cols, int value) {
        int[][] g = new int[rows][cols];
        for (int[] row : g) Arrays.fill(row, value);
        return g;
    }

    /** Edges of a path 0-1-2-...-(n-1): {{0, 1}, {1, 2}, ...}. */
    public static int[][] chain(int n) {
        return chain(0, n - 1);
    }

    /** Edges of a path first-(first+1)-...-last: {{first, first + 1}, ..., {last - 1, last}}. */
    public static int[][] chain(int first, int last) {
        int[][] e = new int[Math.max(0, last - first)][];
        for (int i = 0; i < e.length; i++) e[i] = new int[] {first + i, first + i + 1};
        return e;
    }

    /** Edges of a cycle 0 → 1 → ... → (n-1) → 0. */
    public static int[][] ring(int n) {
        int[][] e = new int[n][];
        for (int i = 0; i < n; i++) e[i] = new int[] {i, (i + 1) % n};
        return e;
    }

    // ---------------------------------------------------------------- internals

    private interface Matcher {
        boolean matches(Object got);
    }

    /** Per-check time limit. Big "stress" inputs only pass with the intended time complexity. */
    public static long timeLimitMs = 3000;

    private static void run(Supplier<?> actual, String name, Matcher matcher, Object expected) {
        Object got;
        // Run on a daemon thread with a big stack: deep (but correct) recursion doesn't StackOverflow,
        // and an infinite loop / exponential solution shows up as TLE instead of hanging the whole run.
        java.util.concurrent.CompletableFuture<Object> result = new java.util.concurrent.CompletableFuture<>();
        Thread th = new Thread(null, () -> {
            try {
                result.complete(actual.get());
            } catch (Throwable t) {
                result.completeExceptionally(t);
            }
        }, "check", 512L * 1024 * 1024);
        th.setDaemon(true);
        th.start();
        try {
            got = result.get(timeLimitMs, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.util.concurrent.TimeoutException e) {
            recordFail(name);
            System.out.println("      TLE: no answer within " + timeLimitMs + " ms (infinite loop, or too slow for this input)");
            return;
        } catch (Throwable t) {
            Throwable cause = t instanceof java.util.concurrent.ExecutionException && t.getCause() != null ? t.getCause() : t;
            recordFail(name);
            System.out.println("      threw:    " + cause);
            return;
        }
        if (matcher.matches(got)) {
            passed++;
            System.out.println(PASS + "  " + name);
        } else {
            recordFail(name);
            System.out.println("      expected: " + show(expected));
            System.out.println("      got:      " + show(got));
        }
    }

    static boolean same(Object a, Object b) {
        if (a == null || b == null) return a == b;
        if (a.getClass().isArray() || b.getClass().isArray()) {
            return Arrays.deepEquals(new Object[] {a}, new Object[] {b});
        }
        if (a instanceof Number x && b instanceof Number y && !(a instanceof Double) && !(b instanceof Double)) {
            return x.longValue() == y.longValue();
        }
        return a.equals(b);
    }

    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof String s) return "\"" + s + "\"";
        if (o instanceof char[][] g) {
            StringJoiner j = new StringJoiner(", ", "[", "]");
            for (char[] row : g) j.add(new String(row));
            return j.toString();
        }
        if (o.getClass().isArray()) {
            String s = Arrays.deepToString(new Object[] {o});
            return s.substring(1, s.length() - 1);
        }
        return o.toString();
    }

    private static List<String> sortedStrings(Collection<?> c) {
        List<String> out = new ArrayList<>();
        for (Object o : c) out.add(show(o));
        Collections.sort(out);
        return out;
    }

    private static List<String> deepSorted(Collection<?> c) {
        List<String> out = new ArrayList<>();
        for (Object inner : c) {
            out.add(inner instanceof Collection<?> col ? sortedStrings(col).toString() : show(inner));
        }
        Collections.sort(out);
        return out;
    }
}
