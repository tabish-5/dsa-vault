package StriverATZ.StackQueues.MonotonicStack;

import java.util.Stack;

public class NextGreaterElementII {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int index = -1, max = Integer.MIN_VALUE, n = nums.length;
        for(int i =0; i < n; i++){
            if(max < nums[i]){
                max = nums[i];
                index = i;
            }
        }
        int[] temp = new int[n];
        st.push(max);
        temp[index] = -1;
        for (int idx =((index -1)%n +n)%n; idx != index;idx = ((idx-1)%n +n)%n) {
            if (st.isEmpty() || nums[idx] >= st.peek()) {
                while(!st.isEmpty() && nums[idx] >= st.peek()){
                    st.pop();
                }
                if(st.isEmpty()) temp[idx] = -1;
                else temp[idx] = st.peek();
                st.add(nums[idx]);
            }else{
                temp[idx] = st.peek();
                st.add(nums[idx]);
            }
        }


        return temp;
    }
}
