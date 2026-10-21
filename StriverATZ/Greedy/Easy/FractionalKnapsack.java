package StriverATZ.Greedy.Easy;

import java.util.Arrays;

public class FractionalKnapsack {
    public double fractionalKnapsack(int[] val, int[] wt, long cap) {
        // Your code goes here
        double[][] ratio = new double[val.length][2];
        double count =0, cp = cap;
        for(int i =0; i< val.length; i++){
            ratio[i][0] = (double) val[i]/wt[i];
            ratio[i][1] = wt[i];
        }
        // print(ratio);
        Arrays.sort(ratio, (b, a) -> Double.compare(a[0], b[0]));
        // print(ratio);
        int idx = 0;
        while(cp >0 && idx < ratio.length){
            if(cp >= ratio[idx][1]){
                cp -= ratio[idx][1];
                count += ratio[idx][0] * ratio[idx][1];
            }else{
                count += ratio[idx][0] * cp;
                cp -= cp;
            }
            idx++;
        }



        return count;
    }
}
