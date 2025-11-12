# Exercise 1.4.38

_Naive 3-sum implementation._ Run experiments to evaluate the following
implementation of the inner loop of `ThreeSum`:

```java
for (int i = 0; i < N; i++)
    for (int j = 0; j < N; j++)
        for (int k = 0; k < N; k++)
            if (i < j && j < k)
                if (a[i] + a[j] + a[k] == 0)
                    cnt++;
```

Do so by developing a version of `DoublingTest` that computes the ratio of the
running times of this program and `ThreeSum`.

---

## The problem

Two programs, same asymptotic order of growth, very different clocks. The book's
`ThreeSum` iterates `i < j < k` directly, examining
$N(N-1)(N-2)/6 \approx N^3/6$ triples. The naive version above sweeps the full
$N^3$ cube of index combinations and _filters_ with `if (i < j && j < k)` — same
answer, same $\Theta(N^3)$, but it visits every triple $6$ times' worth of index
space (all orderings plus repeats) and rejects most of it. This exercise makes a
point the doubling test alone can't: **order of growth is not the whole story —
constants are real, measurable, and sometimes a factor of six.**

### What to build

A modified `DoublingTest` that, for each $N$ (doubling), times _both_ programs
on the same input array and prints the ratio naive/standard:

|   $N$ | Naive time | Naive factor | Book time | Book factor | Ratio |
| ----: | ---------: | -----------: | --------: | ----------: | ----: |
| $250$ |          … |            — |         … |           — |     ? |
| $500$ |          … |            ? |         … |           ? |     ? |

Each factor is a time divided by the time in the row above. Does the ratio
settle as $N$ doubles, and at what value?

### Questions to guide your solution

1. Take $N = 4$. By hand, how many times does each program reach its innermost
   test?
2. For general $N$, what is the ratio of those two counts, and what does it
   settle on as $N$ grows? Should the measured ratio of running times land at
   that value, below it or above it, and what does that depend on?
3. Each program by itself should take about $8$ times as long when $N$ doubles.
   Check that both do. What does that tell you about how the two programs
   differ?
4. Does the measured ratio hold steady as $N$ doubles? From the value it settles
   on, work out how much one index test costs compared with one pass of the
   array line.

### 1. Counting by hand

Each program has one innermost test that everything else exists to reach, so
count how often each reaches it when $N = 4$.

The naive version chooses `i`, `j` and `k` independently, each from the four
values $0$ to $3$, repeats allowed. By the multiplication rule it reaches
`if (i < j && j < k)`

$$4 \cdot 4 \cdot 4 = 64$$

times. The book's `ThreeSum` only ever holds indices with $i < j < k$. Each pass
is a choice of three different indices out of the four, and once the three are
chosen there is only one way to put them in increasing order, so the number of
passes is the number of ways to choose $3$ items from $4$ when order does not
matter. That is the binomial coefficient

$$\binom{n}{k} = \frac{n!}{k!\,(n-k)!}$$

with $n = 4$ and $k = 3$:

$$
\begin{aligned}
\binom{4}{3} &= \frac{4!}{3!\,(4-3)!} \\
&= \frac{4!}{3! \cdot 1!} \\
&= \frac{4 \cdot 3 \cdot 2 \cdot 1}{(3 \cdot 2 \cdot 1) \cdot 1} \\
&= \frac{24}{6} \\
&= 4
\end{aligned}
$$

The $3!$ underneath is what removes the duplicate orderings: any three indices
can be arranged in $3! = 6$ ways, and only the increasing one is a pass. The
book's version reaches its `if` line $4$ times, once for each of $(0, 1, 2)$,
$(0, 1, 3)$, $(0, 2, 3)$ and $(1, 2, 3)$.

So at $N = 4$ the naive version reaches its test $64$ times and the book's
version $4$ times. Those four are the only naive passes that get through the
index test; the other $60$ are turned away having compared loop counters and
nothing else.

### 2. The prediction

The hand count used two rules, and both work for any $N$. The multiplication
rule gives the naive version

$$N \cdot N \cdot N = N^3$$

passes, and choosing three indices out of $N$ gives the book's version

$$\binom{N}{3} = \frac{N(N-1)(N-2)}{6}$$

Now divide one count by the other. Dividing by a fraction is multiplying by it
turned over, and then one $N$ cancels from the top and the bottom.

$$
\begin{aligned}
\frac{\text{naive passes}}{\text{book passes}} &= N^3 \div \frac{N(N-1)(N-2)}{6} \\
&= N^3 \times \frac{6}{N(N-1)(N-2)} \\
&= \frac{6N^3}{N(N-1)(N-2)} \\
&= \frac{6N^2}{(N-1)(N-2)}
\end{aligned}
$$

|   $N$ |    Naive passes | Book passes |  Ratio |
| ----: | --------------: | ----------: | -----: |
|   $4$ |            $64$ |         $4$ |   $16$ |
|  $10$ |       $1{,}000$ |       $120$ | $8.33$ |
| $100$ | $1{,}000{,}000$ | $161{,}700$ | $6.18$ |

The first row is the hand count. For large $N$ the $-1$ and $-2$ stop mattering,
the bottom behaves like $N^2$, and the ratio settles on $6$, approaching it from
above.

Turned over, the same numbers say what fraction of the naive passes get through
the index test: $4/64 = 1/16$ at $N = 4$, settling on $1/6$. The passes that get
through are exactly the book's passes, the same triples reaching the same array
line. The other $5/6$ are turned away.

Six times as many passes means six times the running time only if every pass
costs the same, and the two kinds of pass do different work. For large $N$, each
pass of the book's version corresponds to six naive passes: five turned away at
the index test, and one that pays for the index test and then the array line.

Put made-up prices on the two lines to see how much that matters. With the index
test at $2$ units and the array line at $10$, the book's one pass costs $10$ and
the naive six cost

$$
\begin{aligned}
6 \text{ tests} + 1 \text{ array line} &= 6 \times 2 + 10 \\
&= 22
\end{aligned}
$$

| Index test | Array line | Book, one pass | Naive, six passes | Ratio |
| ---------: | ---------: | -------------: | ----------------: | ----: |
|        $2$ |       $10$ |           $10$ |              $22$ | $2.2$ |
|       $10$ |       $10$ |           $10$ |              $70$ |   $7$ |

The same six-to-one count gives $2.2$ with a cheap test and $7$ with a dear one.
Counting fixes the number of passes; the ratio of running times depends on what
the index test costs next to the array line.

In the real programs the index test is the cheap one: it compares loop counters
the processor already has to hand, where the array line reads three elements,
adds them and compares the sum with zero. So the prediction is a measured ratio
below $6$, and above $1$ because the naive version does everything the book's
does plus the tests. How far below is what the experiment measures.

### 3. The control

The prediction rests on two pass counts, $N^3$ for the naive version and about
$N^3/6$ for the book's. Both are cubic, so doubling $N$ should multiply either
count by the same amount:

$$
\begin{aligned}
(2N)^3 &= 2^3 \cdot N^3 \\
&= 8N^3
\end{aligned}
$$

If each program's running time follows its pass count, each should take about
$8$ times as long whenever $N$ doubles. The experiment times both programs on
the same random array at each size. Times are in seconds, each factor is a time
divided by the time in the row above, and the ratio is the naive time divided by
the book's.

|       $N$ | Naive time | Naive factor | Book time | Book factor |  Ratio |
| --------: | ---------: | -----------: | --------: | ----------: | -----: |
| $1{,}024$ |    $0.125$ |            — |   $0.095$ |           — | $1.32$ |
| $2{,}048$ |    $1.012$ |       $8.10$ |   $0.748$ |      $7.89$ | $1.35$ |
| $4{,}096$ |    $7.972$ |       $7.88$ |   $5.891$ |      $7.87$ | $1.35$ |

These are the last three rows of the experiment's output, which is given in full
under The solution. Smaller sizes finish too quickly to time reliably.

All four factors sit close to $8$, so each program alone behaves as a cubic one
should. And because both grow by the same factor, the naive version never falls
further behind: it takes about $1.35$ times as long as the book's at every size.
One more doubling would put the two near $64$ and $47$ seconds, still about a
third apart.

So the two programs have the same order of growth and differ only by a constant
factor. Moving the $i < j < k$ rule out of the loop bounds and into a test costs
a fixed share of the running time, not a worse growth rate.

### 4. Reading the result

The control showed the ratio holding steady as $N$ doubles, at about $1.35$. The
prediction started from made-up prices and produced a ratio; now the measured
ratio can be run backward through the same model to find the price.

Keep the array line at $10$ units, so the book's one pass costs $10$. The ratio
is the naive total divided by the book's total, which fixes what the naive six
passes must cost:

$$
\begin{aligned}
\text{naive total} &= \text{ratio} \times \text{book total} \\
&= 1.35 \times 10 \\
&= 13.5
\end{aligned}
$$

Those six passes are six index tests plus one pass through the array line, so
taking the array line away leaves the six tests, and sharing that between them
gives one:

$$
\begin{aligned}
\text{six index tests} &= \text{naive total} - \text{array line} \\
&= 13.5 - 10 \\
&= 3.5 \\[6pt]
\text{one index test} &= 3.5 \div 6 \\
&\approx 0.58
\end{aligned}
$$

Set beside the two made-up rows from the prediction, the measured one is a much
cheaper test than either:

| Index test | Array line | Book, one pass | Naive, six passes |  Ratio |
| ---------: | ---------: | -------------: | ----------------: | -----: |
|     $0.58$ |       $10$ |           $10$ |            $13.5$ | $1.35$ |
|        $2$ |       $10$ |           $10$ |              $22$ |  $2.2$ |
|       $10$ |       $10$ |           $10$ |              $70$ |    $7$ |

The $10$ was arbitrary, so state the result without it: one pass through the
array line costs about as much as

$$10 \div 0.58 \approx 17$$

index tests. The index test is the cheap one, as predicted, and by a wide
margin, which is why six times as many passes costs only about $35\%$ more time.

This is a reading through a simple model, not a direct measurement. The figure
for an index test covers everything a turned-away pass does, stepping its loop
counter included, and it belongs to the machine these times came from. Treat
$17$ as a rough size, not a constant.

### The solution

The experiment keeps the two counting methods side by side, so the only lines
that differ between them are the loop bounds and the index test. For each size
it builds one random array, times the naive count and then the book's count on
that same array, and prints both times, how much each grew since the previous
row, and the naive time divided by the book's.

```java
public static int naiveCount(int[] a) {
    int N = a.length;
    int cnt = 0;

    for (int i = 0; i < N; i++)
        for (int j = 0; j < N; j++)
            for (int k = 0; k < N; k++)
                if (i < j && j < k)
                    if (a[i] + a[j] + a[k] == 0)
                        cnt++;

    return cnt;
}

public static int bookCount(int[] a) {
    int N = a.length;
    int cnt = 0;

    for (int i = 0; i < N; i++)
        for (int j = i + 1; j < N; j++)
            for (int k = j + 1; k < N; k++)
                if (a[i] + a[j] + a[k] == 0)
                    cnt++;

    return cnt;
}

private static int[] randomValues(int n) {
    int MAX = 1000000;
    int[] a = new int[n];

    for (int i = 0; i < n; i++) {
        a[i] = StdRandom.uniformInt(-MAX, MAX);
    }

    return a;
}

public static void main(String[] args) {
    int smallest = 1 << 1; // 2
    int largest = 1 << 12; // 4096

    System.out.printf("%10s %12s %14s %12s %13s %8s%n", "N", "Naive time", "Naive factor", "Book time",
            "Book factor", "Ratio");

    double previousNaiveTime = 0;
    double previousBookTime = 0;

    for (int N = smallest; N <= largest; N *= 2) {
        int[] values = randomValues(N);

        Stopwatch naiveTimer = new Stopwatch();
        naiveCount(values);
        double naiveTime = naiveTimer.elapsedTime();

        Stopwatch bookTimer = new Stopwatch();
        bookCount(values);
        double bookTime = bookTimer.elapsedTime();

        double ratio = naiveTime / bookTime;

        String naiveFactor = previousNaiveTime > 0 ? String.format("%.2f", naiveTime / previousNaiveTime) : "-";
        String bookFactor = previousBookTime > 0 ? String.format("%.2f", bookTime / previousBookTime) : "-";

        System.out.printf("%10d %12.3f %14s %12.3f %13s %8.2f%n", N, naiveTime, naiveFactor, bookTime, bookFactor,
                ratio);

        previousNaiveTime = naiveTime;
        previousBookTime = bookTime;
    }
}
```

- **One array per size, shared by both methods.** A new array is needed at every
  doubling because its length changes, but within a row both methods must count
  the same triples, or the two times are not measuring the same job.
- **The book's count is repeated here unchanged.** Timing is done from outside a
  method, by reading a stopwatch before and after the call, so neither count
  needs altering to be measured.
- **The table starts at $N = 2$ on purpose.** Those early rows finish too
  quickly for their times to mean anything, but they run both methods many times
  before the rows that matter, so the large sizes are not timed from a standing
  start. The run-in is not always enough: in the output below the $512$ row is
  still slow, with the naive version at $3.21$ times the book's, and that spoils
  the factors on the $1{,}024$ row, which divide by the $512$ times. Read the
  times and the ratio from $1{,}024$ up, and the factors from $2{,}048$ up.
- **The factors come from the program, not a calculator.** Each row remembers
  the previous row's two times, so the control for question 3 is printed
  alongside the ratio.

Both methods are cubic. The naive one reaches its index test $N^3$ times and the
book's reaches the array line $N(N-1)(N-2)/6$ times, about $N^3/6$, so each
takes about $8$ times as long when $N$ doubles and the last row dominates the
running time of the whole experiment.

**Verification.** The two methods return the same count on $2{,}440$ random
arrays of every length from $0$ to $60$, of which $1{,}060$ contain at least one
triple summing to zero, and on a $400$-element array with $3{,}921$ such
triples. One run of the experiment, times in seconds:

|       $N$ | Naive time | Naive factor | Book time | Book factor |  Ratio |
| --------: | ---------: | -----------: | --------: | ----------: | -----: |
|       $2$ |    $0.000$ |            — |   $0.000$ |           — | $2.92$ |
|       $4$ |    $0.000$ |       $1.00$ |   $0.000$ |      $1.00$ | $2.92$ |
|       $8$ |    $0.000$ |       $2.89$ |   $0.000$ |      $2.42$ | $3.48$ |
|      $16$ |    $0.000$ |       $7.47$ |   $0.000$ |      $5.00$ | $5.20$ |
|      $32$ |    $0.000$ |       $5.73$ |   $0.000$ |      $6.89$ | $4.33$ |
|      $64$ |    $0.001$ |       $4.03$ |   $0.000$ |      $8.32$ | $2.10$ |
|     $128$ |    $0.001$ |       $1.98$ |   $0.001$ |      $2.07$ | $2.00$ |
|     $256$ |    $0.002$ |       $1.52$ |   $0.000$ |      $0.54$ | $5.68$ |
|     $512$ |    $0.046$ |      $21.16$ |   $0.014$ |     $37.47$ | $3.21$ |
| $1{,}024$ |    $0.125$ |       $2.71$ |   $0.095$ |      $6.58$ | $1.32$ |
| $2{,}048$ |    $1.012$ |       $8.10$ |   $0.748$ |      $7.89$ | $1.35$ |
| $4{,}096$ |    $7.972$ |       $7.88$ |   $5.891$ |      $7.87$ | $1.35$ |

The last two rows give factors of $8.10$ and $7.88$ for the naive version and
$7.89$ and $7.87$ for the book's, and the ratio over the last three rows is
$1.32$, $1.35$ and $1.35$.

<br />
<br />
