package dp;
import java.util.*;
import java.io.*;

public class FrogJumpI {

    public static void driverCode() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int heights[] = new int[n];
        for (int i = 0; i < n; i++) {
            heights[i] = sc.nextInt();
        }
        int res = TabulatedSolution.frogJump(n, heights);
        System.out.println(res);

        int res2 = PrevSolution.frogJump(n, heights);
        System.out.println(res2);

        int time_comparison = TimeComparison.checkTime(new TabulatedSolution(), new PrevSolution());
        System.out.println("Time comparison (Tabulated - Prev): " + time_comparison +
                " nanoseconds");
    }

    public static void main(String[] args) {
        driverCode();
    }

    
}

class TabulatedSolution {
    public static int frogJump(int n, int heights[]) {
        if (n == 1) return 0;

        int[] dp = new int[n];
        dp[0] = 0;
        dp[1] = Math.abs(heights[1] - heights[0]);

        for (int i = 2; i < n; i++) {
            dp[i] = Math.min(
                dp[i - 1] + Math.abs(heights[i] - heights[i - 1]),
                dp[i - 2] + Math.abs(heights[i] - heights[i - 2])
            );
        }

        return dp[n - 1];
    }
}

class PrevSolution {
    public static int frogJump(int n, int heights[]) {
        if (n == 1) return 0;

        int prev2 = 0;
        int prev1 = Math.abs(heights[1] - heights[0]);

        for (int i = 2; i < n; i++) {
            int current = Math.min(
                prev1 + Math.abs(heights[i] - heights[i - 1]),
                prev2 + Math.abs(heights[i] - heights[i - 2])
            );
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}

class TimeComparison {
    public static int checkTime(TabulatedSolution s1, PrevSolution s2) {
        long startTime = System.nanoTime();
        s1.frogJump(1000, new int[1000]);
        long endTime = System.nanoTime();
        long duration1 = endTime - startTime;

        startTime = System.nanoTime();
        s2.frogJump(1000, new int[1000]);
        endTime = System.nanoTime();
        long duration2 = endTime - startTime;

        return (int) (duration1 - duration2);
    }
}