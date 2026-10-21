package StriverATZ.Greedy.Medium;

import java.util.Arrays;

public class DivideIntervalsIntoMinimumNumberofGroups {
    public int minGroups(int[][] intervals) {
        int n = intervals.length;
        int[] st = new int[n];
        int[] en = new int[n];
        for (int i = 0; i < n; i++) {
            st[i] = intervals[i][0];
            en[i] = intervals[i][1];
        }
        Arrays.sort(st);
        Arrays.sort(en);
        if (en[0] >= st[n-1]) return n;
        int j = 0, c = 0;
        for (int s : st) {
            if (s > en[j]) {
                j++;
            } else {
                c++;
            }
        }
        return c;








        // int n = intervals.length;
        // if (n <=1) return 1;
        // int result = 0;
        
        // Arrays.sort(intervals, (a,b) -> a[0] - b[0]);
        // if(intervals[0][1] >= intervals[n -1][0]) return n;
        
        // int idx = 0;
        // int[] map = new int[n];
        
        // while (idx < n) {
        //     for (int i = 0; i < map.length; i++) {
        //         if (map[i] < intervals[idx][0]) {
        //             map[i] = intervals[idx][1];
        //             result = Math.max(result, i);
        //             break;
        //         }
        //     }
        //     idx++;
        // }
        // // for (int i = 0; i < map.length; i++) {
        // //     if (map[i] == 0) {
        // //         return i;
        // //     }
        // // }

        // return result +1;
        // // return n;
    }
}
