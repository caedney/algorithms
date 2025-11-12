# Exercise 1.4.39

_Improved accuracy for doubling test_. Modify `DoublingRatio` to take a second
command-line argument that specifies the number of calls to make to
`timeTrial()` for each value of `N`. Run your program for 10, 100, and 1,000
trials and comment on the precision of the results.

---

## Correction

The exercise asks for "a second command-line argument", but the `DoublingRatio`
printed on page 193 reads no arguments at all, so there is no first one for it
to follow. Here the number of trials is the program's one and only argument.

## The problem

`DoublingRatio` (page 193) times `ThreeSum.count()` **once** per value of $N$
and prints the ratio to the previous $N$. One measurement per data point is
fragile: the machine may be busy with something else for part of the run, and a
very short run is hard to time at all. The remedy is to repeat the measurement.
The exercise asks you to make the number of repeats an argument and then say
what repetition buys.

### What to build

A modified `DoublingRatio` that takes the number of trials as its only argument
and, for each $N$ (doubling), calls `timeTrial()` that many times, averages the
times and prints the ratio of that average to the average for the previous $N$:

|   $N$ | Average time | Ratio |
| ----: | -----------: | ----: |
| $250$ |            … |     ? |
| $500$ |            … |     ? |

Run it with $10$, $100$ and $1{,}000$ trials. How does the ratio column change
from one run to the next?

### Questions to guide your solution

1. The book's `DoublingRatio` times each $N$ once. Suppose one of those times
   comes out too high. How many of the printed ratios does it spoil, and in
   which direction each?
2. Now make several trials per $N$ and average them. If one trial is off by the
   same amount as before, how far off is the average with $10$ trials, with
   $100$ and with $1{,}000$? What does that say the ratios should do?
3. A cubic program's ratio should be $8$. Run with $10$, $100$ and $1{,}000$
   trials: how far do the printed ratios stray from $8$ at each, and how large
   an $N$ can you afford to reach at $1{,}000$ trials?
4. Did each tenfold increase in trials buy the improvement question 2 predicted?
   At which sizes did repetition help most, and is there any wobble left that
   more trials do not remove?

### 1. One bad time

The book's program prints one ratio per row: the time for this $N$ divided by
the time for the previous $N$. Every time after the first is therefore used
twice, once on top of a division and once underneath the next one.

Take a cubic program whose true times are $1$, $8$, $64$ and $512$, and suppose
the measurement at $N = 500$ comes out as $10$ instead of $8$.

|       $N$ | True time | True ratio | Measured time | Measured ratio |
| --------: | --------: | ---------: | ------------: | -------------: |
|     $250$ |       $1$ |          — |           $1$ |              — |
|     $500$ |       $8$ |        $8$ |          $10$ |           $10$ |
| $1{,}000$ |      $64$ |        $8$ |          $64$ |          $6.4$ |
| $2{,}000$ |     $512$ |        $8$ |         $512$ |            $8$ |

One bad time spoils two ratios, and in opposite directions. Its own row reads
high, $10 / 1 = 10$, because the bad time is on top of the division. The next
row reads low, $64 / 10 = 6.4$, because the same bad time is now underneath. The
row after that, $512 / 64 = 8$, is untouched.

So with one trial per $N$, a single disturbed measurement shows up as a ratio
that is too high followed at once by one that is too low, and nothing in the
output says which of the times was at fault.

### 2. The prediction

One bad time did that much damage because it was the only measurement for its
row. Keep the same disturbance, a trial at $N = 500$ that reads $10$ where the
true time is $8$, but now make $10$ trials at that size and average them. Nine
read $8$ and one reads $10$:

$$
\begin{aligned}
\text{average} &= \frac{\text{sum of the times}}{\text{number of trials}} \\[6pt]
&= \frac{9 \cdot 8 + 10}{10} \\[6pt]
&= \frac{82}{10} \\[6pt]
&= 8.2
\end{aligned}
$$

The trial was off by $2$, but the average is off by only $0.2$: the error is
shared out over every trial. With $100$ trials it is shared a hundred ways and
with $1{,}000$ trials a thousand ways. The ratios follow, taking the averages at
$250$ and $1{,}000$ to be the true $1$ and $64$:

|    Trials | Average at $500$ |  Off by | Ratio at $500$ | Ratio at $1{,}000$ |
| --------: | ---------------: | ------: | -------------: | -----------------: |
|       $1$ |             $10$ |     $2$ |           $10$ |              $6.4$ |
|      $10$ |            $8.2$ |   $0.2$ |          $8.2$ |             $7.80$ |
|     $100$ |           $8.02$ |  $0.02$ |         $8.02$ |             $7.98$ |
| $1{,}000$ |          $8.002$ | $0.002$ |        $8.002$ |            $7.998$ |

The two ratios are still pushed in opposite directions, one above $8$ and one
below, but both close in on $8$ as the trials grow.

That gives a prediction for the run. Going from $10$ trials to $100$ to
$1{,}000$, the ratio column should settle toward $8$, and each tenfold increase
in trials should bring it about ten times closer.

### 3. The run

The prediction was that the ratio column settles toward $8$ as the trials grow.
These are the ratios from the three runs, taken from the experiment in the
solution, with the last column showing how far each row moved between $10$
trials and $1{,}000$:

|       $N$ | $10$ trials | $100$ trials | $1{,}000$ trials |   Moved |
| --------: | ----------: | -----------: | ---------------: | ------: |
|     $250$ |     $2.686$ |      $4.767$ |          $7.390$ | $4.704$ |
|     $500$ |     $4.205$ |      $7.162$ |          $8.116$ | $3.911$ |
| $1{,}000$ |     $7.467$ |      $7.609$ |          $7.760$ | $0.293$ |
| $2{,}000$ |     $7.579$ |      $7.645$ |          $7.628$ | $0.049$ |
| $4{,}000$ |     $7.733$ |      $7.753$ |          $7.763$ | $0.030$ |
| $8{,}000$ |     $7.906$ |      $8.146$ |          $8.097$ | $0.191$ |

More trials changed the small rows enormously and the large rows hardly at all.
At $250$ the ratio went from $2.686$ to $7.390$; at $4{,}000$ it went from
$7.733$ to $7.763$. Nor is it always "more trials, closer to $8$": at $2{,}000$
the $100$-trial ratio is nearer $8$ than the $1{,}000$-trial one, and at
$8{,}000$ the $10$-trial ratio is nearer than both of the others.

The time column explains the split. One call takes about $0.001$ seconds at
$250$ and about $1.5$ seconds at $4{,}000$. An interruption of $0.001$ seconds
doubles the first measurement and changes the second by less than a tenth of a
percent. A single trial at a small size is mostly disturbance, and it takes many
trials to average that away; a single trial at a large size is already nearly
all signal.

The cost runs the other way. At $1{,}000$ trials the $8{,}000$ row averaged
$12.388$ seconds a call:

$$
\begin{aligned}
\text{time for the row} &= 12.388 \cdot 1{,}000 \\
&= 12{,}388 \text{ seconds} \\
&\approx 3.4 \text{ hours}
\end{aligned}
$$

The next row would take about $8$ times as long, roughly $99$ seconds a call and
so about $99{,}000$ seconds, which is $27.5$ hours. So $8{,}000$ is as far as
$1{,}000$ trials can reasonably go.

Repetition is cheap at the small sizes, where it moved the ratio by about $4$,
and very expensive at the large sizes, where it moved it by $0.03$.

### 4. Reading the result

The run showed where repetition moved the ratio. What remains is whether it
moved it the way the prediction said: each tenfold increase in trials bringing
the ratio about ten times closer to $8$. Take the $4{,}000$ row, whose ratios
were $7.733$, $7.753$ and $7.763$, and measure the gap left to $8$ after each
run. The predicted column starts from the same $0.267$ and divides by $10$ each
time.

|    Trials | Predicted gap | Measured gap |
| --------: | ------------: | -----------: |
|      $10$ |       $0.267$ |      $0.267$ |
|     $100$ |      $0.0267$ |      $0.247$ |
| $1{,}000$ |     $0.00267$ |      $0.237$ |

The prediction said the gap would all but vanish. The run says it barely moved.

The prediction rested on one idea: the error comes from an occasional bad trial,
and averaging shares it out over the good ones. A gap that survives $1{,}000$
trials is not that kind of error. It splits the error into two kinds:

- **Scatter**: trials that differ from one another, like the one bad trial in
  the prediction. Averaging shrinks it.
- **A steady offset**: something every trial at that size shares. Averaging
  leaves it exactly where it was, because the average of $1{,}000$ trials that
  are each about $3\%$ short is about $3\%$ short.

The $250$ row is the contrast:

|    Trials | Gap at $250$ | Gap at $4{,}000$ |
| --------: | -----------: | ---------------: |
|      $10$ |      $5.314$ |          $0.267$ |
|     $100$ |      $3.233$ |          $0.247$ |
| $1{,}000$ |      $0.610$ |          $0.237$ |

At $250$ the gap falls a long way as the trials grow, so that row is mostly
scatter, and repetition does roughly what the prediction said, though not by
exactly ten each time. At $4{,}000$ the gap sits still, so that row is nearly
all steady offset. On this machine, going from $2{,}000$ to $4{,}000$ really
does take about $7.75$ times as long, and no number of trials turns that into
$8$.

The $8{,}000$ row needs the times as well as the ratios:

|       $N$ | $10$ trials | $100$ trials | $1{,}000$ trials |
| --------: | ----------: | -----------: | ---------------: |
| $4{,}000$ |     $1.525$ |      $1.524$ |          $1.530$ |
| $8{,}000$ |    $12.055$ |     $12.416$ |         $12.388$ |

The three times at $4{,}000$ agree to within $0.006$ seconds. At $8{,}000$ they
differ by $0.361$ seconds, about $3\%$, and it is the $10$-trial run that stands
apart; the $100$-trial and $1{,}000$-trial runs agree with each other. So of the
three ratios at $8{,}000$, namely $7.906$, $8.146$ and $8.097$, the one closest
to $8$ is the one to trust least. It landed near $8$ because its scatter
happened to fall that way. The two longer runs say the real figure is about
$8.1$.

A ratio above $8$ is not a contradiction. $8$ is where the ratio settles, not a
ceiling. `ThreeSum` examines every choice of three indices out of $N$, and the
ratio of those counts comes down to $8$ from above:

|  $N$ | Triples examined |  Ratio |
| ---: | ---------------: | -----: |
|  $4$ |              $4$ |      — |
|  $8$ |             $56$ |   $14$ |
| $16$ |            $560$ |   $10$ |
| $32$ |        $4{,}960$ | $8.86$ |

For any $N$, doubling it multiplies the count by

$$
\begin{aligned}
\frac{\binom{2N}{3}}{\binom{N}{3}} &= \frac{2N(2N-1)(2N-2)/6}{N(N-1)(N-2)/6} \\[6pt]
&= \frac{2N(2N-1)(2N-2)}{N(N-1)(N-2)} \\[6pt]
&= \frac{2N(2N-1) \cdot 2(N-1)}{N(N-1)(N-2)} \\[6pt]
&= \frac{4(2N-1)}{N-2}
\end{aligned}
$$

and at $N = 4{,}000$ that is

$$
\begin{aligned}
\frac{4 \cdot 7{,}999}{3{,}998} &= \frac{31{,}996}{3{,}998} \\[6pt]
&\approx 8.003
\end{aligned}
$$

So counting accounts for $8.003$ at that size, not $8.1$. The rest comes from
the other half of the running time, which is how long each step takes. "Cubic
means $8$" assumes one step costs the same at every size. Where a step is
slightly slower at the larger size the ratio lands above $8$, as at $8{,}000$;
where it is slightly faster the ratio lands below, as from $1{,}000$ to
$4{,}000$. The experiment shows these offsets are steady; it does not say what
causes them.

That is the comment on precision the exercise asks for. The tenfold prediction
did not hold, because it assumed all the error was scatter. Repetition helped
most at the small sizes, where the error was scatter. What is left at the large
sizes is steady, about $7.6$ to $7.8$ up to $4{,}000$ and about $8.1$ at
$8{,}000$, and more trials do not remove it. More trials make the ratio more
repeatable, not closer to $8$.

### The solution

The change is confined to `main` in `DoublingRatio`. `timeTrial()` is the
book's, untouched; `main` now reads the number of trials and, wherever the book
made one call to `timeTrial()`, makes that many and averages them.

```java
public static void main(String[] args) {
    int numberOfTrials = args.length > 0 ? Integer.parseInt(args[0]) : 1;
    double prev = 0;

    for (int i = 0; i < numberOfTrials; i++) {
        prev += timeTrial(125);
    }

    prev /= numberOfTrials;

    for (int N = 250; true; N += N) {
        double time = 0;

        for (int i = 0; i < numberOfTrials; i++) {
            time += timeTrial(N);
        }

        time /= numberOfTrials;

        StdOut.printf("%6d %9.3f ", N, time);
        StdOut.printf("%8.3f\n", time / prev);

        prev = time;
    }
}
```

The decisions that matter:

- **The repetition is a loop around `timeTrial()`, not a change inside it.** The
  exercise asks for a number of calls to it. Each call builds a fresh random
  array, so the average is taken over different inputs as well as over different
  moments on the machine.
- **The starting time at $125$ is averaged too.** The book makes one call there
  before the loop. Left as a single call, the first ratio would divide an
  average by one unaveraged measurement.
- **The time printed is the average for one call, not the total.** The ratio is
  the same either way, because both rows are divided by the same number of
  trials. The average keeps the time column comparable from one run to the next,
  whatever the number of trials.
- **Three decimal places, where the book prints one.** The runs differ from one
  another in the second and third places. The time at $250$ then prints as
  $0.000$ in the longer runs; the ratio is worked out from the unrounded figure,
  so nothing is lost.
- **The loop has no end, as in the book.** The program is stopped by hand once
  the last row worth waiting for has printed.
- **With no argument it makes one trial per size**, which is the book's
  behaviour.

**Cost.** With $T$ trials every row takes $T$ times as long as it does with one.
Each row takes about $8$ times as long as the row before it, so the last row
dominates: the rows before it add roughly a seventh on top. At $1{,}000$ trials
the $8{,}000$ row alone is about $3.4$ hours.

**Verification.** The three runs were made on the same machine, left alone while
they ran and kept awake for the long one. Their time columns are a check on the
averaging: from $500$ to $4{,}000$ the average time for one call agrees across
all three runs to within $0.006$ seconds, which it could not do if the trials
were being summed or divided wrongly. The rows at $250$ and $500$ are mostly
scatter at $10$ trials and should not be read as ratios until the longer runs;
from $1{,}000$ up, every run is usable.

$10$ trials:

|       $N$ | Average time |   Ratio |
| --------: | -----------: | ------: |
|     $250$ |      $0.001$ | $2.686$ |
|     $500$ |      $0.003$ | $4.205$ |
| $1{,}000$ |      $0.026$ | $7.467$ |
| $2{,}000$ |      $0.197$ | $7.579$ |
| $4{,}000$ |      $1.525$ | $7.733$ |
| $8{,}000$ |     $12.055$ | $7.906$ |

$100$ trials:

|       $N$ | Average time |   Ratio |
| --------: | -----------: | ------: |
|     $250$ |      $0.000$ | $4.767$ |
|     $500$ |      $0.003$ | $7.162$ |
| $1{,}000$ |      $0.026$ | $7.609$ |
| $2{,}000$ |      $0.197$ | $7.645$ |
| $4{,}000$ |      $1.524$ | $7.753$ |
| $8{,}000$ |     $12.416$ | $8.146$ |

$1{,}000$ trials:

|       $N$ | Average time |   Ratio |
| --------: | -----------: | ------: |
|     $250$ |      $0.000$ | $7.390$ |
|     $500$ |      $0.003$ | $8.116$ |
| $1{,}000$ |      $0.026$ | $7.760$ |
| $2{,}000$ |      $0.197$ | $7.628$ |
| $4{,}000$ |      $1.530$ | $7.763$ |
| $8{,}000$ |     $12.388$ | $8.097$ |

The figures that matter are the ratios from $1{,}000$ up in the last table:
$7.760$, $7.628$, $7.763$ and $8.097$. They are steady from run to run and they
are not $8$.

<br />
<br />
