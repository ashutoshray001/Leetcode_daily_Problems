class Solution {
    int dx[] = {-1,0,1,0};
    int dy[] = {0,1,0,-1};

    public int dfs(int nr, int nc, int[][] grid, boolean vist[][]) {
        vist[nr][nc] = true;
        int count = 1;

        for(int i = 0; i < 4; i++) {
            int r = nr + dx[i];
            int c = nc + dy[i];

            if(r >= 0 && r < grid.length && c >= 0 && c < grid[0].length
                    && !vist[r][c] && grid[r][c] == 1) {
                count += dfs(r, c, grid, vist);
            }
        }

        return count;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean vist[][] = new boolean[n][m];
        int max = 0;

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1 && !vist[i][j]) {
                    int area = dfs(i, j, grid, vist);
                    max = Math.max(max, area);
                }
            }
        }

        return max;
    }
}