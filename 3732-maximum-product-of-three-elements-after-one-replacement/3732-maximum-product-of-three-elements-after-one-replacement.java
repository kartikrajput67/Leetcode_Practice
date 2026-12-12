class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long ans = 1;
        long max = 0, secMax = 0;
        for(int i=0; i<n; i++){
            if(Math.abs(nums[i]) > max){
                secMax = max;
                max = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i]) > secMax) secMax = Math.abs(nums[i]);
        }
        ans = max*secMax*100000;
        return ans;
    }
}