public class CountNumberofNiceSubarrays {
    public int numberOfSubarrays(int[] nums, int k) {
        int[] num = new int[nums.length];
        for (int i = 0; i < num.length; i++) {
            if (nums[i] % 2 == 0) num[i] =0;
            else num[i] =1;
        }
        return atMost(num, k) - atMost(num, k - 1);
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
