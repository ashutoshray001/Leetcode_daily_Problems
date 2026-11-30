class Solution {
    int[] dx = {-1, 0, 1, 0};
    int[] dy = {0, 1, 0, -1};
    class Pair{
        int fst;
        int sec;
        Pair(int fst, int sec){
            this.fst=fst;
            this.sec=sec;
        }
    }
    public void bfs(int sr, int sc, int orgColor, int color, int[][] image) {
        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(sr,sc));
        image[sr][sc] = color;

        while (!q.isEmpty()) {
            Pair f = q.poll();

            int i = f.fst;
            int j = f.sec;

            for (int k = 0; k < 4; k++) {
                int ii = i + dx[k];
                int jj = j + dy[k];

                if (ii < 0 || jj < 0 || ii >= image.length ||
                    jj >= image[0].length || image[ii][jj] != orgColor) {
                    continue;
                }

                q.add(new Pair(ii,jj));
                image[ii][jj] = color;
            }
        }
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int orgColor = image[sr][sc];

        if (orgColor == color) return image;

        bfs(sr, sc, orgColor, color, image);

        return image;
    }
}