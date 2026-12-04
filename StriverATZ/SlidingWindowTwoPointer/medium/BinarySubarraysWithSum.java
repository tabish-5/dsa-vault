public class BinarySubarraysWithSum {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int count =0, temp, n = nums.length;
        for (int i = 0; i < n; i++) {
            temp = 0;
            for (int j = i; j < n; j++) {
                temp += nums[j];
                if (temp == goal) count++;
                else if (temp > goal) break;
            }
        }

        return count;
    }

    public int numSubarraysWithSumBetter(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    private int atMost(int[] nums, int goal) {
        int r = 0, sum = 0, res = 0;
        for (int l = 0; l < nums.length; l++) {
            sum += nums[l];
            while (sum > goal && r <= l) {
                sum -= nums[r];
                r++;
            }
            res += l - r + 1;
        }
        return res;
    }
}
