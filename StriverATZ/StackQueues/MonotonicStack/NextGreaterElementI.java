package StriverATZ.StackQueues.MonotonicStack;

import java.util.Stack;

public class NextGreaterElementI {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int[] temp = new int[nums2.length];
        for (int idx = nums2.length -1; idx >= 0; idx--) {
            if (st.isEmpty() || nums2[idx] > st.peek()) {
                while(!st.isEmpty() && nums2[idx] > st.peek()){
                    st.pop();
                }
                if(st.isEmpty()) temp[idx] = -1;
                else temp[idx] = st.peek();
                st.add(nums2[idx]);
            }else{
                temp[idx] = st.peek();
                st.add(nums2[idx]);
            }
        }

        int[] ans = new int[nums1.length];
        for (int i = 0; i < ans.length; i++) {
            for (int j = 0; j < temp.length; j++) {
                if (nums1[i] == nums2[j]) {
                    ans[i] = temp[j];
                }
            }
        }

        return ans;
    }
}
