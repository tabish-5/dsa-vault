package StriverATZ.Greedy.Medium;

import java.util.Arrays;

public class JobSequencingProblem {
    public int[] JobScheduling(int[][] Jobs) {
         // Sort jobs by profit in descending order
        Arrays.sort(Jobs, (a, b) -> b[2] - a[2]);

        // Find maximum deadline
        int maxDeadline = 0;
        for (int[] job : Jobs) {
            maxDeadline = Math.max(maxDeadline, job[1]);
        }

        // slot[i] = true means time slot i is occupied
        boolean[] slot = new boolean[maxDeadline + 1];

        int jobCount = 0;
        int maxProfit = 0;

        // Try to schedule each job
        for (int[] job : Jobs) {
            // int jobId = job[0];
            int deadline = job[1];
            int profit = job[2];

            // Find the latest free slot before or on deadline
            for (int t = deadline; t >= 1; t--) {
                if (!slot[t]) {
                    slot[t] = true;
                    jobCount++;
                    maxProfit += profit;
                    break;
                }
            }
        }

        return new int[]{jobCount, maxProfit};

    }
}
