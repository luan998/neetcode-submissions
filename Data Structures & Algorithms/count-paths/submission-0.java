class Solution {
    public int uniquePaths(int m, int n) {
        int[][] cache = new int[m][n];
        return memoization(0,0, m, n, cache);
    }
    public int memoization(int m, int n , int rows, int cols, int[][] cache){
        if(m == rows || n == cols){
            return 0;
        }
        if(cache[m][n] != 0){
            return cache[m][n];
        }

        if(m == rows-1 && n == cols-1){
            return 1;
        }

        cache[m][n] = memoization(m+1, n, rows, cols, cache)
                    + memoization(m, n+1, rows, cols, cache);
        return cache[m][n];
    }
}
