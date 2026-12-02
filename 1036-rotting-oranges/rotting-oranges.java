
class Pair {
    int row;
    int col;

    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Solution {
    int dx[] = {-1, 0, 1, 0};
    int dy[] = {0, 1, 0, -1};

    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int dist[][] = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<Pair> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.add(new Pair(i, j));
                    dist[i][j] = 0;
                }
            }
        }

        int max = 0;

        while (!q.isEmpty()) {
            Pair front = q.poll();

            int r = front.row;
            int c = front.col;

            for (int k = 0; k < 4; k++) {
                int nr = r + dx[k];
                int nc = c + dy[k];

                if (nr >= 0 && nc >= 0 && nr < n && nc < m
                    && grid[nr][nc] == 1 && dist[nr][nc] == -1) {

                    dist[nr][nc] = dist[r][c] + 1;
                    grid[nr][nc] = 2;

                    q.add(new Pair(nr, nc));

                    max = Math.max(max, dist[nr][nc]);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }

        return max;
    }
}
