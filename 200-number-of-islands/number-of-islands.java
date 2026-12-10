class Solution {
    public void dfs(int i, int j, char grid[][], boolean visit[][]) {
        int n = grid.length;
        int m = grid[0].length;

        if(i < 0 || j < 0 || i >= n || j >= m || grid[i][j] == '0' || visit[i][j]){
            return;
        }

        visit[i][j] = true;

        dfs(i+1,j,grid,visit);
        dfs(i,j+1,grid,visit);
        dfs(i-1,j,grid,visit);
        dfs(i,j-1,grid,visit);
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean visit[][] = new boolean[n][m];
        int count = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){

                if(grid[i][j] == '1' && !visit[i][j]){
                    dfs(i,j,grid,visit);
                    count++;
                }
            }
        }

        return count;
    }
}