package common;

import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;

/**
 * Table-driven test runner: give it your solution, a list of (inputs → expected output) cases,
 * and it runs every case against every matching method, then prints a results table at the end.
 *
 * <pre>{@code
 * import static common.Judge.*;
 *
 * judge(new Q1_ClimbingStairs(),          // runs EVERY public method that takes these inputs
 *     given(2).expect(2),
 *     given(3).expect(3),
 *     given(5).expect(8));
 *
 * judge(s, "twoSum",                       // or just one method, by name
 *     given(new int[] {2, 7, 11, 15}, 9).expect(new int[] {0, 1}).unordered());
 *
 * Judge.of(s).only("subsets").unorderedDeep().timeoutMs(5000)   // full control
 *     .run(given(new int[] {1, 2}).expect(List.of(List.of(), List.of(1), List.of(2), List.of(1, 2))));
 *
 * design(LFUCache.class,                   // LeetCode "design" format, pasted straight from the problem
 *     ops("LFUCache", "put", "put", "get", "put", "get"),
 *     args(a(2), a(1, 1), a(2, 2), a(1), a(3, 3), a(2)),
 *     outs(null, null, null, 1, null, -1));
 * }</pre>
 *
 * What it handles for you:
 * <ul>
 *   <li>Inputs are deep-copied for every run, so one method mutating an array can't break the next one.
 *       TreeNode/ListNode inputs are copied too, keeping node identity across arguments
 *       (e.g. LCA's p and q still point into the copied tree), and cycles survive.</li>
 *   <li>void methods (in-place problems like Set Matrix Zeroes) are checked against argument 0 after the call;
 *       use {@code .checkArg(i)} for a different argument.</li>
 *   <li>TreeNode/ListNode answers compare by value: expect {@code List.of(1, 2, 3)}, {@code ListNode.of(1, 2, 3)},
 *       or just a number when the answer is a single node (LCA).</li>
 *   <li>Every case has a time limit (2s default) so an infinite loop shows up as TLE instead of hanging.</li>
 *   <li>Calls run on a thread with a big stack, so deep recursion doesn't StackOverflow on normal inputs.</li>
 * </ul>
 */
public final class Judge {

    private Judge() {}

    // ================================================================= building cases

    public enum Mode { EXACT, UNORDERED, UNORDERED_DEEP, CLOSE }

    /** One test case: inputs, expected output, and how to compare. */
    public static final class Case {
        final Object[] inputs;
        Object expected;
        boolean hasExpected;
        Mode mode;          // null = use the runner's default
        String name;
        Integer checkArg;   // null = return value (or arg 0 for void methods)

        Case(Object[] inputs) {
            this.inputs = inputs;
        }

        /** The answer you expect the method to return. */
        public Case expect(Object expected) {
            this.expected = expected;
            this.hasExpected = true;
            return this;
        }

        /** Label shown in the output instead of the inputs. */
        public Case name(String name) {
            this.name = name;
            return this;
        }

        /** Order of the answer's items doesn't matter (permutations, Top K, Two Sum indices). */
        public Case unordered() {
            this.mode = Mode.UNORDERED;
            return this;
        }

        /** Neither the order of the lists nor inside each list matters (subsets, combination sum, group anagrams). */
        public Case unorderedDeep() {
            this.mode = Mode.UNORDERED_DEEP;
            return this;
        }

        /** Doubles equal within 1e-5 (medians, averages). */
        public Case close() {
            this.mode = Mode.CLOSE;
            return this;
        }

        /** Compare argument i after the call instead of the return value (in-place problems). */
        public Case checkArg(int i) {
            this.checkArg = i;
            return this;
        }
    }

    // given(...) has fixed-arity overloads on purpose: a single String[] or int[][] passed to a plain
    // Object... parameter would be spread into separate arguments by Java's varargs rules.

    public static Case given(Object a) {
        return new Case(new Object[] {a});
    }

    public static Case given(Object a, Object b) {
        return new Case(new Object[] {a, b});
    }

    public static Case given(Object a, Object b, Object c) {
        return new Case(new Object[] {a, b, c});
    }

    public static Case given(Object a, Object b, Object c, Object d) {
        return new Case(new Object[] {a, b, c, d});
    }

    public static Case given(Object a, Object b, Object c, Object d, Object e) {
        return new Case(new Object[] {a, b, c, d, e});
    }

    public static Case given(Object a, Object b, Object c, Object d, Object e, Object f, Object... more) {
        Object[] all = new Object[6 + more.length];
        all[0] = a; all[1] = b; all[2] = c; all[3] = d; all[4] = e; all[5] = f;
        System.arraycopy(more, 0, all, 6, more.length);
        return new Case(all);
    }

    /** A method that takes no arguments. */
    public static Case givenNothing() {
        return new Case(new Object[0]);
    }

    // ================================================================= running

    /** Runs the cases against every public method of {@code solution} whose parameters fit the inputs. */
    public static void judge(Object solution, Case... cases) {
        of(solution).run(cases);
    }

    /** Runs the cases against one method, by name. */
    public static void judge(Object solution, String method, Case... cases) {
        of(solution).only(method).run(cases);
    }

    public static Runner of(Object solution) {
        return new Runner(solution);
    }

    public static final class Runner {
        private final Object solution;
        private String[] methods;
        private Mode mode = Mode.EXACT;
        private long timeoutMs = 2000;

        Runner(Object solution) {
            this.solution = solution;
        }

        /** Only run these methods (in this order). Default: every public method that fits the inputs. */
        public Runner only(String... methods) {
            this.methods = methods;
            return this;
        }

        public Runner unordered() {
            mode = Mode.UNORDERED;
            return this;
        }

        public Runner unorderedDeep() {
            mode = Mode.UNORDERED_DEEP;
            return this;
        }

        public Runner close() {
            mode = Mode.CLOSE;
            return this;
        }

        /** Time limit per case. Default 2000 ms. */
        public Runner timeoutMs(long ms) {
            timeoutMs = ms;
            return this;
        }

        public void run(Case... cases) {
            if (cases.length == 0) throw new IllegalArgumentException("no test cases given");
            for (Case c : cases) {
                if (!c.hasExpected) throw new IllegalArgumentException("case " + show(c.inputs) + " has no .expect(...)");
            }
            List<Method> targets = resolveMethods(cases[0].inputs);
            List<Row> rows = new ArrayList<>();
            for (Method m : targets) rows.add(runMethod(m, cases));
            printTable(rows);
        }

        private List<Method> resolveMethods(Object[] sample) {
            Class<?> cls = solution.getClass();
            List<Method> out = new ArrayList<>();
            if (methods != null) {
                for (String name : methods) {
                    Method m = findMethod(cls, name, sample);
                    if (m == null) {
                        throw new IllegalArgumentException("no public method " + cls.getSimpleName() + "." + name
                                + " takes (" + typeList(sample) + ")");
                    }
                    out.add(m);
                }
                return out;
            }
            for (Method m : cls.getDeclaredMethods()) {
                int mod = m.getModifiers();
                if (!Modifier.isPublic(mod) || Modifier.isStatic(mod) || m.isSynthetic()) continue;
                if (fits(m, sample)) out.add(m);
            }
            if (out.isEmpty()) {
                throw new IllegalArgumentException("no public method in " + cls.getSimpleName()
                        + " takes (" + typeList(sample) + "). Check the inputs, or name the method: judge(s, \"name\", ...)");
            }
            // getDeclaredMethods() has no stable order: keep the DP drill order, then alphabetical.
            out.sort(Comparator.comparingInt((Method m) -> drillRank(m.getName())).thenComparing(Method::getName));
            return out;
        }

        private Row runMethod(Method m, Case[] cases) {
            Row row = new Row(m.getName());
            Check.section(m.getName());
            for (int i = 0; i < cases.length; i++) {
                Case c = cases[i];
                String label = c.name != null ? c.name : "case " + (i + 1) + ": " + showArgs(c.inputs);
                Object[] args = coerce(m, deepCopy(c.inputs));
                Outcome o = invoke(solution, m, args, timeoutMs);
                row.nanos += o.nanos;
                if (o.timedOut) {
                    fail(row, label, "TLE: no answer within " + timeoutMs + " ms (infinite loop, or too slow)", c);
                    continue;
                }
                if (o.error != null) {
                    fail(row, label, "threw:    " + o.error, c);
                    continue;
                }
                // what to check: the return value, or (in-place problems) an argument after the call
                Integer argIdx = c.checkArg != null ? c.checkArg
                        : m.getReturnType() == void.class && args.length > 0 ? Integer.valueOf(0) : null;
                Object got = argIdx != null ? args[argIdx] : o.value;
                got = emptyIfNullNode(got, argIdx != null ? m.getParameterTypes()[argIdx] : m.getReturnType());
                Mode mode = c.mode != null ? c.mode : this.mode;
                if (matches(got, c.expected, mode)) {
                    row.passed++;
                    Check.passed++;
                    System.out.println(Check.PASS + "  " + label + timing(o.nanos));
                } else {
                    fail(row, label, "expected: " + show(normalize(c.expected)) + "\n     got:      " + show(normalize(got)), c);
                }
            }
            return row;
        }

        private static void fail(Row row, String label, String detail, Case c) {
            row.failed++;
            Check.recordFail(label);
            if (c.name != null) System.out.println("     input:    " + showArgs(c.inputs));
            System.out.println("     " + detail);
        }
    }

    // ================================================================= design problems (LRU Cache, MinStack, ...)

    public static String[] ops(String... ops) {
        return ops;
    }

    /** The argument list of one operation: a(1, 1). Use a() for no arguments. */
    public static Object[] a(Object... args) {
        return args;
    }

    public static Object[][] args(Object[]... args) {
        return args;
    }

    public static Object[] outs(Object... outs) {
        return outs;
    }

    /**
     * Runs a LeetCode-style operation sequence. ops[0] is the constructor; outs[i] is the expected return value
     * of ops[i] (null for void methods / the constructor). Uses EXACT matching, CLOSE for doubles.
     */
    public static void design(Class<?> cls, String[] ops, Object[][] args, Object[] outs) {
        if (ops.length != args.length || ops.length != outs.length) {
            throw new IllegalArgumentException("ops, args and outs must be the same length: "
                    + ops.length + ", " + args.length + ", " + outs.length);
        }
        Check.section(cls.getSimpleName());
        Object obj;
        try {
            obj = construct(cls, args[0]);
        } catch (Throwable t) {
            Check.failed++;
            Check.failedNames.add(cls.getSimpleName() + "  →  " + ops[0] + showArgs(args[0]));
            System.out.println(Check.FAIL + "  " + ops[0] + showArgs(args[0]) + "\n     threw:    " + rootCause(t));
            return;
        }
        int passed = 0, failed = 0;
        long nanos = 0;
        for (int i = 1; i < ops.length; i++) {
            String call = ops[i] + showArgs(args[i]);
            Method m = findMethod(cls, ops[i], args[i]);
            if (m == null) {
                failed++;
                Check.failedNames.add(cls.getSimpleName() + "  →  " + call);
                System.out.println(Check.FAIL + "  " + call + "\n     no public method " + ops[i] + "(" + typeList(args[i]) + ")");
                continue;
            }
            Outcome o = invoke(obj, m, coerce(m, deepCopy(args[i])), 2000);
            nanos += o.nanos;
            if (o.timedOut) {
                failed++;
                Check.failedNames.add(cls.getSimpleName() + "  →  " + call);
                System.out.println(Check.FAIL + "  " + call + "\n     TLE");
                break; // the object may be in a broken state; stop here
            }
            if (o.error != null) {
                failed++;
                Check.failedNames.add(cls.getSimpleName() + "  →  " + call);
                System.out.println(Check.FAIL + "  " + call + "\n     threw:    " + o.error);
                continue;
            }
            Object expected = outs[i];
            Mode mode = expected instanceof Double || expected instanceof Float ? Mode.CLOSE : Mode.EXACT;
            boolean ok = m.getReturnType() == void.class
                    ? expected == null
                    : matches(emptyIfNullNode(o.value, m.getReturnType()), expected, mode);
            if (ok) {
                passed++;
                System.out.println(Check.PASS + "  " + call + (m.getReturnType() == void.class ? "" : " → " + show(normalize(o.value))));
            } else {
                failed++;
                Check.failedNames.add(cls.getSimpleName() + "  →  " + call);
                System.out.println(Check.FAIL + "  " + call + "\n     expected: " + show(normalize(expected))
                        + "\n     got:      " + show(normalize(o.value)));
            }
        }
        Check.passed += passed;
        Check.failed += failed;
        Row row = new Row(cls.getSimpleName() + " (" + (ops.length - 1) + " ops)");
        row.passed = passed;
        row.failed = failed;
        row.nanos = nanos;
        printTable(List.of(row));
    }

    // ================================================================= reporting

    private static final class Row {
        final String method;
        int passed, failed;
        long nanos;

        Row(String method) {
            this.method = method;
        }
    }

    private static void printTable(List<Row> rows) {
        int w = "method".length();
        for (Row r : rows) w = Math.max(w, r.method.length());
        String line = "─".repeat(w + 32);
        System.out.println();
        System.out.println(line);
        System.out.printf("  %-" + w + "s   %-9s %-6s %s%n", "method", "passed", "", "time");
        System.out.println(line);
        int p = 0, t = 0;
        for (Row r : rows) {
            int total = r.passed + r.failed;
            p += r.passed;
            t += total;
            System.out.printf("  %-" + w + "s   %-9s %-6s %s%n", r.method, r.passed + "/" + total,
                    r.failed == 0 ? Check.green("PASS  ") : Check.red("FAIL  "), formatNanos(r.nanos));
        }
        System.out.println(line);
        System.out.println(p == t ? Check.green("  All " + t + " passed.") : "  " + Check.red((t - p) + " failed") + ", " + p + "/" + t + " passed. Keep going.");
        System.out.println(line);
    }

    private static String timing(long nanos) {
        return nanos >= 50_000_000 ? "   (" + formatNanos(nanos) + ")" : "";
    }

    private static String formatNanos(long n) {
        if (n < 1_000_000) return String.format("%.2f ms", n / 1e6);
        if (n < 1_000_000_000) return String.format("%.0f ms", n / 1e6);
        return String.format("%.2f s", n / 1e9);
    }

    // ================================================================= invoking (timeout + big stack)

    private record Outcome(Object value, Throwable error, boolean timedOut, long nanos) {}

    private static Outcome invoke(Object target, Method m, Object[] args, long timeoutMs) {
        m.setAccessible(true);
        CompletableFuture<Outcome> f = new CompletableFuture<>();
        Thread th = new Thread(null, () -> {
            long start = System.nanoTime();
            try {
                Object v = m.invoke(target, args);
                f.complete(new Outcome(v, null, false, System.nanoTime() - start));
            } catch (Throwable t) {
                f.complete(new Outcome(null, rootCause(t), false, System.nanoTime() - start));
            }
        }, "judge-" + m.getName(), 512L * 1024 * 1024);
        th.setDaemon(true); // an infinite loop can't keep the JVM alive
        th.start();
        try {
            return f.get(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            return new Outcome(null, null, true, TimeUnit.MILLISECONDS.toNanos(timeoutMs));
        } catch (InterruptedException | ExecutionException e) {
            return new Outcome(null, e, false, 0);
        }
    }

    private static Object construct(Class<?> cls, Object[] args) throws Exception {
        for (Constructor<?> c : cls.getDeclaredConstructors()) {
            if (paramsFit(c.getParameterTypes(), args)) {
                c.setAccessible(true);
                return c.newInstance(coerce(c.getParameterTypes(), deepCopy(args)));
            }
        }
        throw new IllegalArgumentException("no constructor " + cls.getSimpleName() + "(" + typeList(args) + ")");
    }

    private static Throwable rootCause(Throwable t) {
        while ((t instanceof InvocationTargetException || t instanceof ExecutionException) && t.getCause() != null) {
            t = t.getCause();
        }
        return t;
    }

    // ================================================================= method matching

    private static Method findMethod(Class<?> cls, String name, Object[] args) {
        for (Class<?> k = cls; k != null && k != Object.class; k = k.getSuperclass()) {
            for (Method m : k.getDeclaredMethods()) {
                if (m.getName().equals(name) && !Modifier.isStatic(m.getModifiers()) && fits(m, args)) return m;
            }
        }
        return null;
    }

    private static boolean fits(Method m, Object[] args) {
        return paramsFit(m.getParameterTypes(), args);
    }

    private static boolean paramsFit(Class<?>[] params, Object[] args) {
        if (params.length != args.length) return false;
        for (int i = 0; i < params.length; i++) if (!accepts(params[i], args[i])) return false;
        return true;
    }

    private static final Map<Class<?>, Class<?>> BOX = Map.of(
            int.class, Integer.class, long.class, Long.class, double.class, Double.class,
            boolean.class, Boolean.class, char.class, Character.class, float.class, Float.class,
            short.class, Short.class, byte.class, Byte.class);

    private static boolean accepts(Class<?> p, Object arg) {
        if (arg == null) return !p.isPrimitive();
        if (!p.isPrimitive()) return p.isInstance(arg);
        if (BOX.get(p).isInstance(arg)) return true;
        // widening: an int literal for a long/double parameter
        if (p == long.class) return arg instanceof Integer || arg instanceof Short || arg instanceof Byte;
        if (p == double.class || p == float.class) return arg instanceof Integer || arg instanceof Long;
        return false;
    }

    private static Object[] coerce(Method m, Object[] args) {
        return coerce(m.getParameterTypes(), args);
    }

    private static Object[] coerce(Class<?>[] params, Object[] args) {
        for (int i = 0; i < args.length; i++) {
            if (!(args[i] instanceof Number n) || !params[i].isPrimitive()) continue;
            if (params[i] == long.class) args[i] = n.longValue();
            else if (params[i] == double.class) args[i] = n.doubleValue();
            else if (params[i] == float.class) args[i] = n.floatValue();
        }
        return args;
    }

    private static int drillRank(String name) {
        String n = name.toLowerCase();
        if (n.endsWith("recursive") || n.endsWith("recursion")) return 0;
        if (n.endsWith("memo") || n.endsWith("memoization")) return 1;
        if (n.endsWith("tabulation") || n.endsWith("tab")) return 2;
        if (n.endsWith("spaceoptimized") || n.endsWith("optimized")) return 3;
        return 4;
    }

    // ================================================================= deep copy (fresh inputs per run)

    private static Object[] deepCopy(Object[] inputs) {
        IdentityHashMap<Object, Object> seen = new IdentityHashMap<>();
        Object[] out = new Object[inputs.length];
        for (int i = 0; i < inputs.length; i++) out[i] = copy(inputs[i], seen);
        return out;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static Object copy(Object o, IdentityHashMap<Object, Object> seen) {
        if (o == null) return null;
        Object done = seen.get(o);
        if (done != null) return done;
        Class<?> c = o.getClass();
        if (c.isArray()) {
            int len = Array.getLength(o);
            Object arr = Array.newInstance(c.getComponentType(), len);
            seen.put(o, arr);
            if (c.getComponentType().isPrimitive()) System.arraycopy(o, 0, arr, 0, len);
            else for (int i = 0; i < len; i++) Array.set(arr, i, copy(Array.get(o, i), seen));
            return arr;
        }
        if (o instanceof TreeNode t) {
            TreeNode n = new TreeNode(t.val);
            seen.put(o, n);
            n.left = (TreeNode) copy(t.left, seen);
            n.right = (TreeNode) copy(t.right, seen);
            return n;
        }
        if (o instanceof ListNode l) {
            // iterative so long lists don't recurse deeply; cycles resolve through `seen`
            ListNode head = new ListNode(l.val);
            seen.put(o, head);
            ListNode src = l, dst = head;
            while (src.next != null) {
                Object existing = seen.get(src.next);
                if (existing != null) {
                    dst.next = (ListNode) existing;
                    break;
                }
                ListNode n = new ListNode(src.next.val);
                seen.put(src.next, n);
                dst.next = n;
                dst = n;
                src = src.next;
            }
            return head;
        }
        if (o instanceof List<?> list) {
            List out = new ArrayList<>(list.size());
            seen.put(o, out);
            for (Object x : list) out.add(copy(x, seen));
            return out;
        }
        if (o instanceof Set<?> set) {
            Set out = new LinkedHashSet<>();
            seen.put(o, out);
            for (Object x : set) out.add(copy(x, seen));
            return out;
        }
        if (o instanceof Map<?, ?> map) {
            Map out = new LinkedHashMap<>();
            seen.put(o, out);
            for (Map.Entry<?, ?> e : map.entrySet()) out.put(copy(e.getKey(), seen), copy(e.getValue(), seen));
            return out;
        }
        return o; // strings, boxed numbers, and custom classes are passed as-is
    }

    // ================================================================= comparing

    /** A null TreeNode/ListNode is the empty tree/list, so it matches an expected List.of(). */
    private static Object emptyIfNullNode(Object got, Class<?> declared) {
        if (got == null && (declared == TreeNode.class || declared == ListNode.class)) return List.of();
        return got;
    }

    /** TreeNode / ListNode → level-order / value list, so answers compare by value. */
    private static Object normalize(Object o) {
        if (o instanceof TreeNode t) return TreeNode.toList(t);
        if (o instanceof ListNode l) return ListNode.toList(l);
        return o;
    }

    static boolean matches(Object got, Object expected, Mode mode) {
        // a single-node answer (LCA, cycle start) can be checked against just its value
        if (expected instanceof Number && !(expected instanceof Double)) {
            if (got instanceof TreeNode t) got = t.val;
            else if (got instanceof ListNode l) got = l.val;
        }
        if (expected == null && (got instanceof TreeNode || got instanceof ListNode)) return false;
        got = normalize(got);
        expected = normalize(expected);
        switch (mode) {
            case CLOSE:
                return got instanceof Number g && expected instanceof Number e
                        && Math.abs(g.doubleValue() - e.doubleValue()) < 1e-5;
            case UNORDERED: {
                List<Object> g = elements(got), e = elements(expected);
                return g != null && e != null && sortedShown(g).equals(sortedShown(e));
            }
            case UNORDERED_DEEP: {
                List<Object> g = elements(got), e = elements(expected);
                return g != null && e != null && deepSorted(g).equals(deepSorted(e));
            }
            default:
                if (Check.same(got, expected)) return true;
                // lenient fallback: int[] vs List<Integer>, Long vs Integer inside lists, etc.
                return got != null && expected != null && show(got).equals(show(expected));
        }
    }

    private static List<Object> elements(Object o) {
        if (o instanceof Collection<?> c) return new ArrayList<>(c);
        if (o != null && o.getClass().isArray()) {
            List<Object> out = new ArrayList<>();
            for (int i = 0; i < Array.getLength(o); i++) out.add(Array.get(o, i));
            return out;
        }
        return null;
    }

    private static List<String> sortedShown(List<Object> items) {
        List<String> out = new ArrayList<>();
        for (Object o : items) out.add(show(normalize(o)));
        Collections.sort(out);
        return out;
    }

    private static List<String> deepSorted(List<Object> items) {
        List<String> out = new ArrayList<>();
        for (Object o : items) {
            List<Object> inner = elements(normalize(o));
            out.add(inner != null ? sortedShown(inner).toString() : show(o));
        }
        Collections.sort(out);
        return out;
    }

    // ================================================================= printing

    static String show(Object o) {
        if (o instanceof Collection<?> c) {
            StringJoiner j = new StringJoiner(", ", "[", "]");
            for (Object x : c) j.add(show(normalize(x)));
            return j.toString();
        }
        if (o instanceof Object[] arr && !(o instanceof char[][])) {
            StringJoiner j = new StringJoiner(", ", "[", "]");
            for (Object x : arr) j.add(show(x));
            return j.toString();
        }
        return Check.show(normalize(o));
    }

    private static String showArgs(Object[] args) {
        StringJoiner j = new StringJoiner(", ", "(", ")");
        for (Object a : args) j.add(show(a));
        String s = j.toString();
        return s.length() > 120 ? s.substring(0, 117) + "...)" : s;
    }

    private static String typeList(Object[] args) {
        StringJoiner j = new StringJoiner(", ");
        for (Object a : args) j.add(a == null ? "null" : a.getClass().getSimpleName());
        return j.toString();
    }
}
