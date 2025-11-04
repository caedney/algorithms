package algorithms;

import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

/**
 * Doubling ratio. Times {@code ThreeSum.count()} on random arrays of size 250,
 * 500, 1000 and so on, doubling each time, and prints each size with its
 * running time and the ratio of that time to the previous one. The loop has no
 * end, so stop the program by hand.
 * 
 * <pre>
 * ./gradlew run -PmainClass=DoublingRatio
 * </pre>
 */
public class DoublingRatio {
    public static double timeTrial(int N) {
        int MAX = 1000000;
        int[] a = new int[N];

        for (int i = 0; i < N; i++)
            a[i] = StdRandom.uniformInt(-MAX, MAX);

        Stopwatch timer = new Stopwatch();
        ThreeSum.count(a);

        return timer.elapsedTime();
    }

    public static void main(String[] args) {
        double prev = timeTrial(125);

        for (int N = 250; true; N += N) {
            double time = timeTrial(N);
            StdOut.printf("%6d %7.1f ", N, time);
            StdOut.printf("%5.1f\n", time / prev);
            prev = time;
        }
    }
}
