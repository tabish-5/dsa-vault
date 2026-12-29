package StriverATZ.StackQueues.hard;

import java.util.Stack;

public class LargestRectangleinHistogram {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int ans = 0, curr, width, n = heights.length;
        int[] nse = new int[n];
        int[] pse = new int[n];

        for (int i = n-1 ; i >= 0; i--) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) st.pop();
            nse[i] = st.isEmpty()? n : st.peek();
            st.add(i);
        }

        st.clear();

        for (int i = 0 ; i < n; i++) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) st.pop();
            pse[i] = st.isEmpty()? -1 : st.peek();
            st.add(i);
        }
        
        for (int i = 0; i < n; i++) {
            width = nse[i] -pse[i] -1;
            curr = heights[i] * width;
            ans = Math.max(curr, ans);
        }

        return ans;
    }
}
