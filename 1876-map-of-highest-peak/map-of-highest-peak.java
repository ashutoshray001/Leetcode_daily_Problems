class Solution {
    class Pair {
        int row, col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    int dx[] = {-1, 0, 1, 0};
    int dy[] = {0, 1, 0, -1};

    public int[][] highestPeak(int[][] isWater) {

        int n = isWater.length;
        int m = isWater[0].length;

        int ans[][] = new int[n][m];

        Queue<Pair> q = new LinkedList<>();

        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (isWater[i][j] == 1) {
                    ans[i][j] = 0;
                    q.add(new Pair(i, j));
                } else {
                    ans[i][j] = -1;
                }
            }
        }

        while (!q.isEmpty()) {

            Pair p = q.poll();

            int row = p.row;
            int col = p.col;

            for (int i = 0; i < 4; i++) {

                int nr = row + dx[i];
                int nc = col + dy[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m
                    && ans[nr][nc] == -1) {

                    ans[nr][nc] = ans[row][col] + 1;

                    q.add(new Pair(nr, nc));
                }
            }
        }

        return ans;
    }
}