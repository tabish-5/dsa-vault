import java.util.HashMap;

public class SubarrayswithKDifferentIntegers {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k, new HashMap<>()) - atMost(nums, k - 1, new HashMap<>());
    }

    private int atMost(int[] nums, int goal, HashMap<Integer, Integer> hm) {
        int r = 0, sum = 0, res = 0;
        for (int l = 0; l < nums.length; l++) {
            // sum += nums[l];
            hm.put(nums[l], hm.getOrDefault(nums[l], 0) +1);
            while (hm.size() > goal && r <= l) {
                // sum -= nums[r];
                hm.put(nums[r], hm.get(nums[r]) -1);
                if (hm.get(nums[r]) ==0) {
                    hm.remove(nums[r]);
                }
                r++;
            }
            res += l - r + 1;
        }
        return res;
    }
}
