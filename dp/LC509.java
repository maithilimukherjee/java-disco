package dp;

public class LC509 {

    public static void main(String[] args) {
        Solution1 s = new Solution1();
        Solution2 s2 = new Solution2();

        int time_comparison = Time.checkTime(s, s2);
        int n = 7;
        int res = s.fib(n);
        System.out.println(res);
    }
    
}

class Solution1 {
    public int fib(int n) {

        if(n<=1)
        return n;

        else
        return fib(n-2) + fib(n-1);
        
    }
}

class Solution2 {
    public int fib(int n) {

        if(n<=1)
        return n;

        int prev2 = 0;
        int prev1 = 1;

        for(int i=2; i<=n; i++)
        {
            int t = prev2 + prev1;
            prev2 = prev1;
            prev1 = t;
        }

        return prev1;
        
    }
}

class Time {
    public static int checkTime(Solution1 s1, Solution2 s2) {
        long startTime = System.nanoTime();
        s1.fib(40);
        long endTime = System.nanoTime();
        long duration1 = endTime - startTime;

        startTime = System.nanoTime();
        s2.fib(40);
        endTime = System.nanoTime();
        long duration2 = endTime - startTime;

        System.out.println("Solution1 time: " + duration1 + " nanoseconds");
        System.out.println("Solution2 time: " + duration2 + " nanoseconds");

        return (int)(duration1 - duration2);
    }
}