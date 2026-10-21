package StriverATZ.Greedy.Easy;

import java.util.Arrays;

public class AssignCookis {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        
        int left =0, right =0;
        int count =0;
        while(left < g.length && right < s.length){
            if(g[left] <= s[right]){
                count++;
                left++;
                right++;
            }
            else{
                right++;
            }
        }



        return count;
    }
}
