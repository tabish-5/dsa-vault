package StriverATZ.StackQueues.hard;

public class TrappingRainWater {
    public int trap(int[] height) {
        int len = height.length;
        if (len <= 1)
            return 0;
        int idx = 1;
        int ans = 0;
        int[] prefix = new int[len];
        int[] postfix = new int[len];
        prefix[0] = height[0];
        while (idx <= len - 1) {
            prefix[idx] = Math.max(prefix[idx - 1], height[idx]);
            idx++;
        }
        postfix[len - 1] = height[len - 1];
        idx = len - 2;
        while (idx >= 0) {
            postfix[idx] = Math.max(postfix[idx + 1], height[idx]);
            idx--;
        }
        idx = 0;
        while (idx < len) {
            ans += Math.min(prefix[idx], postfix[idx]) - height[idx];
            idx++;
        }
        return ans;
    }
}
