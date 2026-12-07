package dp;

public class LC198 {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {2, 7, 9, 3, 1};
        int res = s.rob(nums);
        System.out.println(res);
    }
    
}

class Solution {
    public int rob(int[] nums) {

        if(nums.length==1)
        return nums[0];

        if(nums.length==2)
        return Math.max(nums[0],nums[1]);

        int[] dp = new int[nums.length];

        dp[0] = nums[0];
        dp[1] = Math.max(nums[1],dp[0]);

        int pick = 0;
        int notpick = 0;

        for(int i = 2; i<nums.length; i++)
        {
            pick = nums[i] + dp[i-2];
            notpick = dp[i-1];

            dp[i] = Math.max(pick, notpick);
        }

        return dp[nums.length-1];
        
    }
}