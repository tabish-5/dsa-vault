package StriverATZ.Greedy.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if (n <=1) {
            return intervals;
        }
        List<int[]> resuList = new ArrayList<>();
        Arrays.sort(intervals, (a,b) -> a[0] -b[0]);
        int[] temp = intervals[0];
        int idx = 0;

        while (idx < n) {
            if (temp[1] >= intervals[idx][0]) {
                temp[1] = Math.max(intervals[idx][1], temp[1]);
                idx++;
                continue;
            }
            resuList.add(new int[]{temp[0], temp[1]});
            temp = intervals[idx];
            idx++;
        }
        resuList.add(new int[]{temp[0], temp[1]});
        

        return resuList.toArray(new int[resuList.size()][]);
    }
}
