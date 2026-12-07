package dp;


import java.util.*;

public class FrogJumpK {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int heights[] = new int[n];
        for (int i = 0; i < n; i++) {
            heights[i] = sc.nextInt();
        }
        int res = Solution.frogJumpK(n, k, heights);
        System.out.println(res);
    }
    
}


class Solution {
    public static int frogJumpK(int n, int k, int[] heights) {
        int[] dp = new int[n];
        dp[0] = 0;

        for (int i = 1; i < n; i++) {
            int minEnergy = Integer.MAX_VALUE;

            for (int j = 1; j <= k; j++) {
                if (i - j >= 0) {
                    int jumpCost = dp[i - j] + Math.abs(heights[i] - heights[i - j]);
                    minEnergy = Math.min(minEnergy, jumpCost);
                } else {
                    break; // larger j values will also go below index 0
                }
            }

            dp[i] = minEnergy;
        }

        return dp[n - 1];
    }
}