
class Solution {
    class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    int dx[] = {-1, 0, 1, 0, -1, -1, 1, 1};
    int dy[] = {0, 1, 0, -1, -1, 1, 1, -1};

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        if(grid[0][0] == 1 || grid[n-1][m-1] == 1) {
            return -1;
        }

        int dist[][] = new int[n][m];

        for(int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(0, 0));
        dist[0][0] = 1;

        while(!q.isEmpty()) {
            Pair f = q.poll();

            int r = f.row;
            int c = f.col;

            if(r == n-1 && c == m-1) {
                return dist[r][c];
            }

            for(int k = 0; k < 8; k++) {
                int nr = r + dx[k];
                int nc = c + dy[k];

                if(nr >= 0 && nc >= 0 && nr < n && nc < m
                   && dist[nr][nc] == -1 && grid[nr][nc] == 0) {

                    dist[nr][nc] = dist[r][c] + 1;
                    q.add(new Pair(nr, nc));
                }
            }
        }

        return -1;
    }
}
