class Solution {

            class Pair implements Comparable<Pair> {
            int row;
            int col;
            int time;

            Pair(int row, int col, int time) {
            this.row = row;
            this.col = col;
            this.time = time;
            }

            public int compareTo(Pair p) {
            return this.time - p.time;
            }
            }

            int dx[] = {-1, 0, 1, 0};
            int dy[] = {0, 1, 0, -1};

            public int swimInWater(int[][] grid) {

            int n = grid.length;

            int dist[][] = new int[n][n];

            for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
            }

            PriorityQueue<Pair> pq = new PriorityQueue<>();

            dist[0][0] = grid[0][0];

            pq.add(new Pair(0, 0, grid[0][0]));

            while (!pq.isEmpty()) {

            Pair p = pq.poll();

            int row = p.row;
            int col = p.col;
            int time = p.time;

            if (row == n - 1 && col == n - 1)
            return time;

            if (time > dist[row][col])
            continue;

            for (int i = 0; i < 4; i++) {

            int r = row + dx[i];
            int c = col + dy[i];

            if (r >= 0 && c >= 0 && r < n && c < n) {

            int newTime = Math.max(time, grid[r][c]);

            if (newTime < dist[r][c]) {

            dist[r][c] = newTime;

            pq.add(new Pair(r, c, newTime));
            }
            }
            }
            }

            return -1;
            }
            }
            