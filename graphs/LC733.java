package graphs;

public class LC733 {

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] image = {{1,1,1},{1,1,0},{1,0,1}};
        int sr = 1;
        int sc = 1;
        int color = 2;
        int[][] res = s.floodFill(image, sr, sc, color);
        for(int i=0; i<res.length; i++)
        {
            for(int j=0; j<res[0].length; j++)
            {
                System.out.print(res[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        
        int startColor = image[sr][sc];

        if(startColor==color)
        return image;

        dfs(image, sr, sc, startColor, color);
        return image;


    }

    private void dfs(int[][] image, int r, int c, int startColor, int newColor)
    {

        //base case
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != startColor) {
        return;
    }

        
        image[r][c] = newColor;

        dfs(image, r+1, c, startColor, newColor);
        dfs(image, r-1, c, startColor, newColor);
        dfs(image, r, c-1, startColor, newColor);
        dfs(image, r, c+1, startColor, newColor);

    }
}
