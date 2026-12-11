class Solution {

    int dx[] = {-1, 0, 1, 0};
    int dy[] = {0, 1, 0, -1};

    public void dfs(char[][] board, boolean visit[][], int r, int c) {

        int n = board.length;
        int m = board[0].length;

        visit[r][c] = true;

        for(int k = 0; k < 4; k++) {

            int nr = r + dx[k];
            int nc = c + dy[k];

            if(nr >= 0 && nc >= 0 && nr < n && nc < m
                && !visit[nr][nc] && board[nr][nc] == 'O') {

                dfs(board, visit, nr, nc);
            }
        }
    }

    public void solve(char[][] board) {

        int n = board.length;
        int m = board[0].length;

        boolean visit[][] = new boolean[n][m];

        for(int i = 0; i < n; i++) {

            if(board[i][0] == 'O' && !visit[i][0]) {
                dfs(board, visit, i, 0);
            }

            if(board[i][m-1] == 'O' && !visit[i][m-1]) {
                dfs(board, visit, i, m-1);
            }
        }

        for(int j = 0; j < m; j++) {

            if(board[0][j] == 'O' && !visit[0][j]) {
                dfs(board, visit, 0, j);
            }

            if(board[n-1][j] == 'O' && !visit[n-1][j]) {
                dfs(board, visit, n-1, j);
            }
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(board[i][j] == 'O' && !visit[i][j]) {
                    board[i][j] = 'X';
                }
            }
        }
    }
}