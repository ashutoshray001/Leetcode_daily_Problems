class Solution {
    int[] dx = { -1, 0, 1, 0 };
    int[] dy = { 0, 1, 0, -1 };

    // class Pair{
    //     int fst;
    //     int sec;
    //     Pair(int fst, int sec){
    //         this.fst=fst;
    //         this.sec=sec;
    //     }
    // }
    public void dfs(int i, int j, int orgColor, int color, int[][] image) {
        // Queue<Pair> q = new LinkedList<>();

        // q.add(new Pair(sr,sc));
        image[i][j] = color;

        for (int k = 0; k < 4; k++) {
            int ii = i + dx[k];
            int jj = j + dy[k];

            if (ii < 0 || jj < 0 || ii >= image.length ||
                    jj >= image[0].length || image[ii][jj] != orgColor) {
                continue;
            }

            dfs(ii, jj, orgColor, color, image);
            image[ii][jj] = color;
        }
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int orgColor = image[sr][sc];

        if (orgColor == color)
            return image;

        dfs(sr, sc, orgColor, color, image);

        return image;
    }
}