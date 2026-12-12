class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long[] ans = new long[n];
        for(int i=0; i<n; i++){
            ans[i] = Math.abs((long)nums[i]);
        }
        Arrays.sort(ans);
        return ans[n-1]*ans[n-2]*100000L;
    }
}