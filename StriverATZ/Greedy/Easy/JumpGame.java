package StriverATZ.Greedy.Easy;

public class JumpGame {
    public boolean canJump(int[] nums) {
        if (nums.length <= 1) {
            return true;
        }

        int idx =nums.length-1;

        for (int i = nums.length-2; i >= 0; i--) {
            if (nums[i] >= idx -i) {
                idx = i;
                // arr[i]= true;
            }
        }
        return idx == 0;
    }


}
