package twopointers;

import java.util.*;

public class LC5 {

    public static void main(String[] args) {
        Solution s = new Solution();
        String str = "babad";
        String res = s.longestPalindrome(str);
        System.out.println(res);
    }
}

class Solution {

    private int bestStart = 0;
    private int bestLen = 1;

    public String longestPalindrome(String s) {

        if(s==null||s.length()==0)
        return "";

        bestStart = 0;
        bestLen = 1;

        for(int i = 0; i<s.length(); i++)
        {
            expand(s,i,i);
            expand(s,i,i+1);
        }

        return s.substring(bestStart, bestStart + bestLen);

    }

    private void expand(String s, int left, int right)
    {
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right))
        {
            int currentLen = right - left + 1;
            if (currentLen > bestLen) {
                bestLen = currentLen;
                bestStart = left;
            }

            left--;
            right++;
        }
    }
}
