package StriverATZ.StackQueues.hard;

import java.util.ArrayList;
import java.util.List;

public class NumberofGreaterElementtotheRight {
    public List<Integer> count_NGE(int[] arr, int[] indices) {
        List<Integer> ans = new ArrayList<>();
 
        for (int i = 0; i < indices.length; i++) {
            int idx = indices[i];
            int value = arr[idx];
            int count = 0;
            for (int j = idx + 1; j < arr.length; j++) {
                if (arr[j] > value) {
                    count++;
                }
            }
 
            ans.add(count);
        }
 

        return ans;

    }
}
