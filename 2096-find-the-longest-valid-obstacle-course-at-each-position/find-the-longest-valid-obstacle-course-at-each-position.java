class Solution {
    public int[] longestObstacleCourseAtEachPosition(int[] obstacles) {

        int n = obstacles.length;
        List<Integer> lis = new ArrayList<>();
        int ans[] = new int[n];

        for (int i = 0; i < n; i++) {

            int num = obstacles[i];

            if (lis.isEmpty() || lis.get(lis.size() - 1) <= num) {
                lis.add(num);
                ans[i] = lis.size();
            } else {
                int idx = Collections.binarySearch(lis, num);

                if (idx < 0) {
                    idx = -(idx + 1);
                } else {
                    while (idx < lis.size() && lis.get(idx) <= num) {
                        idx++;
                    }
                }

                lis.add(idx, num);
                ans[i] = idx + 1;
                lis.remove(idx + 1);
            }
        }

        return ans;
    }
}
