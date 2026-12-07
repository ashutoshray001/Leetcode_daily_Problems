class Solution {
    public boolean canFinish(int n, int[][] pre) {
        List<List<Integer>> adj = new ArrayList<>();

        Queue<Integer> q = new LinkedList<>();
        boolean visit[] = new boolean[n];
        int indegr[] = new int[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());

        }

        for (int i = 0; i < pre.length; i++) {
            int a = pre[i][0], b = pre[i][1];
            adj.get(b).add(a);
            indegr[a]++;
        }

        for (int i = 0; i < n; i++) {
            if (indegr[i] == 0) {
                q.add(i);
                visit[i] = true;
            }
        }

        List<Integer> ans = new ArrayList<>();

        while (q.size() > 0) {
            int front = q.remove();
            ans.add(front);
            for (int v : adj.get(front)) {

                indegr[v]--;
                if (indegr[v] == 0) {
                    q.add(v);
                    visit[v] = true;
                }
            }
        }
        if (ans.size() == n)
            return true;
        else
            return false;
    }
}