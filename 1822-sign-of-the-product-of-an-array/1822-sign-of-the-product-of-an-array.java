class Solution {
    private int signFunc(int x){
        if(x>0){
            return 1;
        }
        else if(x==0){
            return 0;
        }
        else{
            return -1;
        }
    }
    public int arraySign(int[] nums) {
        int n = nums.length;
        int product=1;
        for(int i=0; i<n; i++){
            product*=signFunc(nums[i]);  //multiplying with sign(-1 or 1) instead of real no. to avoid overflow
        }
        int res = signFunc(product);
        return res;
    }
}