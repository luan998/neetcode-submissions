class Solution {
    private static final int[][] directions = {{1,0}, {-1,0},
                                                {0,1}, {0,-1}};
                                                
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int ogColor = image[sr][sc];
        if(ogColor != color){
            dfs3(image, sr, sc, ogColor, color);
        }
        return image;
    }

    private void dfs3(int[][] image, int sr, int sc, int ogColor, int color){
        if(sr<0 || sc<0 || sr>= image.length ||
                sc>= image[0].length || image[sr][sc] == color){
            return;
        }
        if(image[sr][sc] == ogColor){
            image[sr][sc] = color;
            for(int[] dir: directions){
                dfs3(image, sr+dir[0], sc+dir[1], ogColor, color);
            }
        }
    }
}