class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<n; i++){
            if(ans.isEmpty() || ans.getLast() < nums[i]){
                ans.add(nums[i]);
            }else{
                int idx = Collections.binarySearch(ans,nums[i]);
                if(idx < 0){
                    idx = -(idx+1);
                }
                ans.set(idx,nums[i]);
            }
        }
    return ans.size();
    }
}