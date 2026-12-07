package dp;

public class LC322 {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] coins1 = {1, 3, 4};
        int amount1 = 6;
        System.out.println("Min Coins (Test Case 1): " + sol.coinChange(coins1, amount1)); // Output: 2

        int[] coins2 = {2};
        int amount2 = 3;
        System.out.println("Min Coins (Test Case 2): " + sol.coinChange(coins2, amount2)); // Output: -1
    }
}

class Solution {
    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount+1];

        for(int i=0; i<amount+1; i++)
        dp[i] = amount+1;

        dp[0] = 0;

        for(int i = 1; i<amount+1; i++)
        {
            for(int coin: coins)
            {
                if(i>=coin)
                dp[i] = Math.min(dp[i], 1+ dp[i-coin]);
            }
        }

        return dp[amount]>amount?-1:dp[amount];
        
    }
}
