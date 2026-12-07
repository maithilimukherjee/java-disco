package dp;

import java.util.Scanner;

public class LC1937 {

    int number_of_testcases = 4;
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        LC1937 runner = new LC1937();
        Solution sol = new Solution();

        for (int t = 1; t <= runner.number_of_testcases; t++) {
            System.out.println("--- Test Case " + t + " ---");
            System.out.print("Enter rows (m) and cols (n): ");
            int m = runner.sc.nextInt();
            int n = runner.sc.nextInt();

            int[][] points = new int[m][n];
            System.out.println("Enter " + m + "x" + n + " grid:");
            for (int r = 0; r < m; r++) {
                for (int c = 0; c < n; c++) {
                    points[r][c] = runner.sc.nextInt();
                }
            }

            long ans = sol.maxPoints(points);
            System.out.println("Max Points: " + ans + "\n");
        }

        runner.sc.close();
    }
}

class Solution {
    public long maxPoints(int[][] points) {
        int m = points.length;
        int n = points[0].length;
        long[] dp = new long[n];

        // Row 0: base case
        for (int c = 0; c < n; c++) {
            dp[c] = points[0][c];
        }

        for (int r = 1; r < m; r++) {
            // 1. Carry strong scores left-to-right
            for (int c = 1; c < n; c++) {
                dp[c] = Math.max(dp[c], dp[c - 1] - 1);
            }

            // 2. Carry strong scores right-to-left
            for (int c = n - 2; c >= 0; c--) {
                dp[c] = Math.max(dp[c], dp[c + 1] - 1);
            }

            // 3. Add current row's points in-place
            for (int c = 0; c < n; c++) {
                dp[c] += points[r][c];
            }
        }

        long ans = 0;
        for (int c = 0; c < n; c++) {
            ans = Math.max(ans, dp[c]);
        }
        return ans;
    }
}