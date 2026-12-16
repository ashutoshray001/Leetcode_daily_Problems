class Solution {
    public class Triplet implements Comparable<Triplet>{
        int row;
        int col;
        int effort;
        Triplet(int row, int col, int effort){
            this.row=row;
            this.col=col;
            this.effort = effort;

        }
        public int compareTo(Triplet t){
            if(this.effort == t.effort) return this.row - t.row;
            return this.effort - t.effort;
        }
    }
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        int ans[][] = new int[n][m];
        for (int i = 0; i < n; i++) {
            Arrays.fill(ans[i], Integer.MAX_VALUE);
        }

        PriorityQueue<Triplet> pq = new PriorityQueue<>();

        pq.add(new Triplet(0,0,0));
        ans[0][0] = 0;
        int dx[] = {-1,0,0,1};
        int dy[] = {0,1,-1,0};

        while(!pq.isEmpty()){
            Triplet top = pq.remove();
            
            int row = top.row;
            int col = top.col;
            if(row == n-1 && col == m-1) break;
            int effort = top.effort;
            for(int k=0; k<4; k++){
                int nr = row + dx[k];
                int nc = col + dy[k];

                if(nr < 0 || nc < 0 || nr > n-1 || nc > m-1) continue;

                int e = Math.abs(heights[row][col] - heights[nr][nc]);

                e = Math.max(e,effort);

                if(e < ans[nr][nc]){
                    ans[nr][nc] = e;
                    pq.add(new Triplet(nr,nc,e));
                }

                
            }
        }
        return ans[n-1][m-1];


    }
}