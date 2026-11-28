# DSA Practice: 30-Day Interview Sprint (Java)

Topics go **hardest → easiest** (DP first, arrays last), so your weakest topics get your freshest energy.
Inside every topic, questions go **easiest → hardest** (Frog Jump before Burst Balloons), so every topic starts with
a warm-up and ends at interview level.

**Start here → [`PLAN.md`](PLAN.md)**: the day-by-day plan with checkboxes.

## Folder layout

```
DSA-practice/
├── PLAN.md                       day-wise plan, tick problems off here
├── 00.Approaches/                every approach in the program, one place: spot it, template, problems that use it
├── 01.DP/                        ← start here (Day 1)
│   ├── README.md                 what's inside this topic
│   ├── study/                    definitions, algorithms, templates: read side by side while solving
│   ├── solve/
│   │   ├── day01/                one folder per day, questions numbered Q1, Q2, ... easy → hard
│   │   │   ├── README.md
│   │   │   ├── Q1_ClimbingStairs.java
│   │   │   └── ...
│   │   └── day02/ ...
│   ├── hints/                    3 hidden hints per problem (nudge → approach → almost there)
│   ├── ability/                  solved Q1-Q3 but stuck on Q4? what to learn to unlock the next question
│   └── good_to_practice/         extra (mostly hard) problems for spare time
├── 02.Graphs/                    Days 8-13
├── 03.Backtracking/              Days 14-16
├── 04.Trees/                     Days 17-20 (+ tries, segment trees)
├── 05.Heaps-Intervals/           Day 21
├── 06.Binary-Search/             Day 22
├── 07.Stack/                     Day 23
├── 08.Linked-List/               Day 24
├── 09.Sliding-Window-Two-Pointers/  Day 25
├── 10.Arrays-Hashing/            Day 26 (+ bits, Java cheat sheet)
├── 11.Mock-Interviews/           Days 27-30
└── lib/common/                   test helpers (Check, Judge, TreeNode, ListNode); you don't need to edit these
```

## When you're stuck

1. **One problem won't budge:** open `<topic>/hints/dayNN.md` and reveal **one** hint at a time
   (nudge → approach → almost there). Give it 10 more minutes after each.
2. **You solved the first few questions of the day but the rest feel impossible:** open `<topic>/ability/dayNN.md`.
   Its approach map shows whether the next question is the **same approach with a twist (➕)** or a **new
   approach (🔀)**, and the section for your last solved question tells you what to read, plus a 10-minute drill
   to do before you retry.
3. **You don't know which technique a problem needs:** [`00.Approaches/README.md`](00.Approaches/README.md) has a
   "signal in the problem → approach" table and every approach with a Java template.

## How each question works

Every question is a ready-to-run Java file: the problem, a link, a hint, an empty method marked `TODO`, and tests in `main`.

1. Open the file, e.g. `01.DP/solve/day01/Q1_ClimbingStairs.java`.
2. Write your solution in the `TODO` method.
3. Click the green ▶ next to `main`. Each case prints a green `PASS` or a red `FAIL` with the expected and actual values,
   and the summary at the end lists every failed case again:

```
PASS  n = 2
FAIL  n = 5
      expected: 8
      got:      5

1 FAILED, 1/2 passed. Keep going.
Failed cases:
  FAIL  n = 5
```

4. All green → `ALL PASSED ... Solved!` → tick it off in `PLAN.md`.
   (Plain text on purpose: IntelliJ's console on Linux shows emoji as blanks. Set `NO_COLOR=1` to drop the colors.)

**DP days 1-3 are special:** every question has four methods: `...Recursive`, `...Memo`, `...Tabulation`,
`...SpaceOptimized`, each with its own tests. Solve all four in order. That drill is what makes DP easy.
Read [`01.DP/study/02-recursion-to-space-optimized.md`](01.DP/study/02-recursion-to-space-optimized.md) first.

## Writing your own test cases: `Judge`

`lib/common/Judge.java` is a table-driven validator that works in any question file in any topic. You list
**inputs → expected output**, and it runs every case against your methods, then prints a results table.

```java
import static common.Judge.*;

public static void main(String[] args) {
    var s = new Q1_ClimbingStairs();

    // No method name: runs EVERY public method that takes these inputs.
    // For DP files that's all 4 steps (Recursive → Memo → Tabulation → SpaceOptimized) in one go.
    judge(s,
        given(2).expect(2),
        given(3).expect(3),
        given(45).expect(1836311903).name("big n"));   // .name() is optional

    // One method by name, plus a comparison mode
    judge(s, "twoSum",
        given(new int[] {2, 7, 11, 15}, 9).expect(new int[] {0, 1}).unordered());

    // Several methods / defaults for every case / a longer time limit
    Judge.of(s).only("subsetsRecursive", "subsetsIterative").unorderedDeep().timeoutMs(5000).run(
        given(new int[] {1, 2}).expect(List.of(List.of(), List.of(1), List.of(2), List.of(1, 2))));

    // Design problems (LRU Cache, MinStack, ...): paste LeetCode's example format
    design(MinStack.class,
        ops("MinStack", "push", "push", "push", "getMin", "pop", "top", "getMin"),
        args(a(),        a(-2),  a(0),   a(-3),  a(),      a(),   a(),   a()),
        outs(null,       null,   null,   null,   -3,       null,  0,     -2));
}
```

Output:

```
— climbStairsMemo —
PASS  case 1: (2)
FAIL  case 2: (3)
     expected: 3
     got:      2
...
─────────────────────────────────────────────────────
  method                      passed           time
─────────────────────────────────────────────────────
  climbStairsRecursive        3/3       PASS    0.21 ms
  climbStairsMemo             1/3       FAIL    0.10 ms
  climbStairsTabulation       3/3       PASS    0.08 ms
  climbStairsSpaceOptimized   0/3       FAIL    6.00 s
─────────────────────────────────────────────────────
  5 failed, 7/12 passed. Keep going.
```

| On a case | Meaning |
|---|---|
| `given(a, b, ...)` | the method's arguments, in order (`givenNothing()` for none) |
| `.expect(x)` | the expected answer |
| `.unordered()` | order of the answer's items doesn't matter |
| `.unorderedDeep()` | order of the lists and inside each list doesn't matter |
| `.close()` | doubles equal within 1e-5 |
| `.checkArg(i)` | compare argument `i` after the call instead of the return value |
| `.name("...")` | label shown instead of the inputs |

Handled for you:

- **Fresh inputs each run.** Arrays, lists, `TreeNode`s and `ListNode`s are deep-copied per method, so one method
  sorting the array can't break the next. Node identity is kept, so in LCA `TreeNode.find(root, 5)` still points
  into the copied tree.
- **In-place problems.** A `void` method (Set Matrix Zeroes, Next Permutation, Sudoku) is checked against argument 0
  after the call.
- **Trees and lists compare by value.** Expect `List.of(3, 2, 1)` or `ListNode.of(3, 2, 1)`. For a tree, use
  level order: `Arrays.asList(3, 9, 20, null, null, 15, 7)`. If the answer is a single node (LCA), expect its value.
  An empty tree or list (`null`) matches `List.of()`.
- **Infinite loops** show as `⏱ TLE` after 2 s instead of hanging. Deep recursion runs on a 512 MB stack.
- `int[]` vs `List<Integer>`, and `int` vs `long`, compare by value.

It shares counters with `Check`, so `summary()` at the end of `main` counts both kinds of test.

## Opening it in IntelliJ

1. **File → Open** → choose the `DSA-practice` folder → **Open as Maven project** (trust the project if asked).
2. Wait for indexing. Every topic folder turns into a source folder (blue icon), set up by `pom.xml`.
3. If it asks for an SDK: **File → Project Structure → SDK** → `/usr/lib/jvm/java-25-openjdk-amd64`.
4. Open `PLAN.md` in one pane and a `study/` file in another (right-click a tab → **Split Right**): study and solve side by side.

## Running from a terminal

```bash
mvn -q compile                                              # compile everything
java -cp target/classes solve.day01.Q1_ClimbingStairs       # run one question (package + class)
java -cp target/classes good_to_practice.MatrixChainMultiplication   # a good_to_practice file
```

## Making it fun

- **Streak:** tick every day in `PLAN.md`. Don't break the chain.
- **Speed runs:** re-solve a solved problem against a timer and try to beat your time.
- **Boss fights:** each topic's last question is its boss. Beat it without the hint for bonus pride.
- **Teach it:** after each topic, explain one study note out loud as if to a junior. If you get stuck, that's your gap.
# Practice-DSA git init git add README.md git commit -m first commit git branch -M main git remote add origin https://github.com/Syed-Farazuddin/Practice-DSA.git git push -u origin main
# Practice-DSA
