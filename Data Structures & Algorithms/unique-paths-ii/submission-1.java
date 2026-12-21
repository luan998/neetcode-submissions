class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if(obstacleGrid.length<=0 || obstacleGrid[0].length<=0){
            return 0;
        }
        int r = obstacleGrid.length;
        int c = obstacleGrid[0].length;
        
        int[][] cache = new int[r][c];
        return memoization(0,0, r, c, obstacleGrid, cache);
    }
    public static int memoization(int m, int n, int rows, int cols, 
    int[][] obstacleGrid, int[][] cache) {
        if(m==rows || n == cols || obstacleGrid[m][n] == 1){
            return 0;
        }

        if(cache[m][n] > 0){
            return cache[m][n];
        }
        if(m == rows - 1 && n == cols -1){
            return 1;
        }

        cache[m][n] = memoization(m+1, n, rows, cols, obstacleGrid, cache)
                    + memoization(m, n+1, rows, cols, obstacleGrid, cache);
        return cache[m][n];
    }
}