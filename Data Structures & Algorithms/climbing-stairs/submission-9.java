class Solution {
    public int climbStairs(int n) {
        int[] stair = new int[n+1];
        for(int i=0; i<=n; i++){
            stair[i] = -1;
        }

        return dfs(stair, n);
    }

    public int dfs(int[] stairs, int n){
        if(n<=1){
            return 1;
        }
        if(stairs[n] != -1){
            return stairs[n];
        }
        stairs[n] = dfs(stairs, n-1) + dfs(stairs, n-2);

        return stairs[n];
    }
}
