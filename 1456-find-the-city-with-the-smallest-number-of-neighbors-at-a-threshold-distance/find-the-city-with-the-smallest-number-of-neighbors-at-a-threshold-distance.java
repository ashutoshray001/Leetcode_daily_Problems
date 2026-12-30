class Solution {

                public int findTheCity(int n, int[][] edges, int Threshold) {

                ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

                for (int i = 0; i < n; i++) {
                adj.add(new ArrayList<>());
                }

                        for (int[] arr : edges) {
                        int u = arr[0];
                        int v = arr[1];
                        int wt = arr[2];

                        adj.get(u).add(new int[]{v, wt});
                        adj.get(v).add(new int[]{u, wt});
                        }

                        int minCity = -1;
                        int minCount = Integer.MAX_VALUE;

                        for (int src = 0; src < n; src++) {

                        int[] dist = new int[n];
                        Arrays.fill(dist, Integer.MAX_VALUE);

                        PriorityQueue<int[]> pq = new PriorityQueue<>(
                        (a, b) -> a[1] - b[1]
                        );

                        dist[src] = 0;
                        pq.add(new int[]{src, 0});

                        while (!pq.isEmpty()) {

                        int[] curr = pq.poll();

                        int node = curr[0];
                        int d = curr[1];

                        if (d > dist[node]) {
                        continue;
                        }

                        for (int[] it : adj.get(node)) {

                        int adjNode = it[0];
                        int wt = it[1];

                        if (d + wt < dist[adjNode]) {

                        dist[adjNode] = d + wt;

                        pq.add(new int[]{adjNode, dist[adjNode]});
                        }
                        }
                        }

                        int count = 0;

                        for (int i = 0; i < n; i++) {
                        if (i != src && dist[i] <= Threshold) {
                        count++;
                        }
                        }

                        if (count <= minCount) {
                        minCount = count;
                        minCity = src;
                        }
                        }

                        return minCity;
                        }
                        }
                        