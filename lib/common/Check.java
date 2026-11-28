package common;

import java.util.*;
import java.util.function.Supplier;

/**
 * Tiny test runner used by every question file.
 *
 * Each check runs your code, compares the answer and prints ✅ or ❌.
 * An exception in your code is reported as ❌ for that case only; the other cases still run.
 */
public final class Check {

    static int passed; // package-private: Judge adds its results here too, so summary() counts both
    static int failed;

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
            System.out.println("🎉 " + passed + "/" + total + " passed. Solved! Tick it off in PLAN.md.");
        } else {
            System.out.println("💪 " + passed + "/" + total + " passed. Keep going.");
        }
        passed = 0;
        failed = 0;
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

    // ---------------------------------------------------------------- internals

    private interface Matcher {
        boolean matches(Object got);
    }

    private static void run(Supplier<?> actual, String name, Matcher matcher, Object expected) {
        Object got;
        try {
            got = actual.get();
        } catch (Throwable t) {
            failed++;
            System.out.println("❌ " + name);
            System.out.println("     threw:    " + t);
            return;
        }
        if (matcher.matches(got)) {
            passed++;
            System.out.println("✅ " + name);
        } else {
            failed++;
            System.out.println("❌ " + name);
            System.out.println("     expected: " + show(expected));
            System.out.println("     got:      " + show(got));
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
