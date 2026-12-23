class Solution {
    public int findMin(int[] arr) {
        int n = arr.length;

        int lo = 0, high = n- 1;
        int min = Integer.MAX_VALUE;
        while(lo <= high){
            int mid = lo +(high-lo)/2;
            if(arr[lo]<=arr[mid]){
                min = Math.min(arr[lo],min);
                lo = mid + 1;
            }else{
                min=Math.min(arr[mid],min);
                high = mid - 1;

            }
        }
        return min;
    }
}