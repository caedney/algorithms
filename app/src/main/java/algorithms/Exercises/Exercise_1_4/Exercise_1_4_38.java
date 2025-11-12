package algorithms.Exercises.Exercise_1_4;

import algorithms.Stopwatch;
import edu.princeton.cs.algs4.StdRandom;

/******************************************************************************
 * Exercise 1.4.38
 * 
 * <p>
 * <i>Naive 3-sum implementation.</i> Run experiments to evaluate the following
 * implementation of the inner loop of <code>ThreeSum</code>:
 * </p>
 * 
 * <pre>
 * <code>
 *for (int i = 0; i < N; i++)
 *    for(int j = 0; j < N; j++)
 *        for (int k = 0; k < N; k++)
 *            if (i < j && j < k)
 *                if(a[i] + a[j] + a[k] == 0)
 *                    cnt++;
 * </code>
 * </pre>
 * 
 * <p>
 * Do so by developing a version of <code>DoublingTest</code> that computes the
 * ratio of the running times of this program and <code>ThreeSum</code>.
 * </p>
 * 
 * <pre>
 * ./gradlew run -PmainClass=Exercises.Exercise_1_4.Exercise_1_4_38
 * </pre>
 ******************************************************************************/
public class Exercise_1_4_38 {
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
}
