class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        if(grid == null || grid.length == 0 || grid[0].length  == 0||
        grid[0][0] == 1) {
            return -1;
        }

        int ROWS = grid.length;
        int COLS = grid[0].length;

        boolean[][] visit = new boolean[ROWS][COLS];
        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[]{0,0});
        visit[0][0] = true;

        int length = 1;
        int[][] neighbors = {{0,1}, {0,-1}, {1,0}, {-1,0},
                             {1,1}, {1,-1}, {-1,1}, {-1,-1}};

        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i = 0; i<size; i++){
                int[] curr = queue.poll();
                int r = curr[0];
                int c = curr[1];

                if(r == ROWS -1 && c == COLS -1){
                    return length;
                }

                for(int[] dir : neighbors) {
                    int nr = r+dir[0];
                    int nc = c+dir[1];

                    if(nr < 0 || nc < 0 || nr == ROWS || nc == COLS ||
                    visit[nr][nc] || grid[nr][nc] == 1){
                        continue;
                    }
                    queue.offer(new int[]{nr, nc});
                    visit[nr][nc] = true;
                }
            }
            length++;
        }
        return -1;
    }
}