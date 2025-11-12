package algorithms;

import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

/**
 * Doubling ratio. Times {@code ThreeSum.count()} on random arrays of size 250,
 * 500, 1000 and so on, doubling each time, and prints each size with its
 * running time and the ratio of that time to the previous one. The loop has no
 * end, so stop the program by hand.
 * 
 * <p>
 * Takes the number of trials as an optional argument, defaulting to 1. Each
 * size is timed that many times and the times are averaged, so the time printed
 * is the average for one call and the ratio is one average divided by the
 * previous one. The argument was added for Exercise 1.4.39.
 * </p>
 * 
 * <pre>
 * ./gradlew run -PmainClass=DoublingRatio
 * ./gradlew run -PmainClass=DoublingRatio --args="1000"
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
}
