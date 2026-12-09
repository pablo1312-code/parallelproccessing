package parallelprocessing.sum;

import java.util.concurrent.RecursiveTask;

/**
 * // Task that returns a Long result
 */
public class SumTask extends RecursiveTask<Long> {
    // Threshold below which sequential execution is faster than forking
    private static final int THRESHOLD = 1_000;

    private final int[] array;
    private final int start;
    private final int end;

    public SumTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        int length = end - start;

        // 1. Base case: compute directly if small enough
        if (length <= THRESHOLD) {
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            return sum;
        }

        // 2. Recursive case: split the array range in half
        int mid = start + (length / 2);
        SumTask leftTask = new SumTask(array, start, mid);
        SumTask rightTask = new SumTask(array, mid, end);

        // Push leftTask onto the pool queue asynchronously
        leftTask.fork();

        // Compute rightTask synchronously in the current thread (avoids thread starvation/overhead)
        long rightResult = rightTask.compute();

        // Wait for leftTask to finish and retrieve its result
        long leftResult = leftTask.join();

        // 3. Join the results
        return leftResult + rightResult;
    }
}
