class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        int maxn = 0;
        int secmax = 0;
        for(int i=0;i<n;i++){
            nums[i] = Math.abs(nums[i]);
            if(nums[i] > maxn){
                secmax = maxn;
                maxn = nums[i];
            }
            else if(secmax < nums[i]){
                secmax = nums[i];
            }
        }
        long prd = (long)maxn * secmax * 100000;
        return prd;
    }
}