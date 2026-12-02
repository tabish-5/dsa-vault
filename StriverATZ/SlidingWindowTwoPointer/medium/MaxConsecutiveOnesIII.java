public class MaxConsecutiveOnesIII {
    public int longestOnes(int[] nums, int k) {
        int left = 0, right = 0, max = 0, count = 0, n = nums.length;

        while (right < n) {
            if (nums[right] == 0) {
                if (count >= k) {
                    while (nums[left] != 0) left++;
                    left++;
                    // left =(left == n-1)? left:left++;

                }else count++;
            }
            right++;
            max = Math.max(max, right -left);
            
        }


        return max;
    }
}
