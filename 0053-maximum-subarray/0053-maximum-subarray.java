class Solution {
    public int maxSubArray(int[] nums) {
        int maxsum = Integer.MIN_VALUE;
        int sum =0;
        for(int right=0;right<nums.length;right++){
            sum += nums[right];
            maxsum = Math.max(sum,maxsum);
            if(sum < 0){
                sum = 0;
            }
        }
        return maxsum;
    }
}