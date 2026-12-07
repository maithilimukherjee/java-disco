package dp;

public class LC213 {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {2, 3, 2};
        int res = s.rob(nums);
        System.out.println(res);
    }
    
}

class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) return nums[0];
        if (n == 2) return Math.max(nums[0], nums[1]);

        int r1 = coreLogic(nums, 0, n - 2);
        int r2 = coreLogic(nums, 1, n - 1);

        return Math.max(r1, r2);
    }

    public int coreLogic(int[] nums, int start, int end) {
        if (start == end) return nums[start];

        int prev2 = nums[start];
        int prev1 = Math.max(nums[start], nums[start + 1]);

        for (int i = start + 2; i <= end; i++) {
            int pick = nums[i] + prev2;
            int notpick = prev1;

            int maxRes = Math.max(pick, notpick);
            prev2 = prev1;
            prev1 = maxRes;
        }

        return prev1;
    }
}