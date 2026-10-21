package StriverATZ.Greedy.Medium;

import java.util.Arrays;

public class SortestJobFirst {
    public long solve(int[] bt) {
        //your code goes here
        if(bt.length <= 1) return (long)0;
        Arrays.sort(bt);
        long count =bt[0];
        for(int i = 1; i < bt.length -1; i++){
            bt[i] += bt[i-1];
            count += bt[i];
        }

        return count/bt.length;

    }
}
