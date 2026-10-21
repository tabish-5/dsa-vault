package StriverATZ.Greedy.Medium;

import java.util.Arrays;

public class NonOverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
        int count = 0, last = Integer.MIN_VALUE;

        for (int i = 0; i < intervals.length; i++) {
            if(intervals[i][0] >= last){
                count++;
                last = intervals[i][1];
            }
        }


        return intervals.length - count;
    }
}
