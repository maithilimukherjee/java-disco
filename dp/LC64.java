import java.util.Arrays;
public class LC64
{
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] grid1 = {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}};
        System.out.println("Min Path Sum (Test Case 1): " + sol.minPathSum(grid1)); // Output: 7

        int[][] grid2 = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("Min Path Sum (Test Case 2): " + sol.minPathSum(grid2)); // Output: 12
    }
}

class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dp[m - 1][n - 1] = grid[m - 1][n - 1];

        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                if (r == m - 1 && c == n - 1) continue;

                int down = (r + 1 < m) ? dp[r + 1][c] : Integer.MAX_VALUE;
                int right = (c + 1 < n) ? dp[r][c + 1] : Integer.MAX_VALUE;

                dp[r][c] = grid[r][c] + Math.min(down, right);
            }
        }

        return dp[0][0];
    }
}