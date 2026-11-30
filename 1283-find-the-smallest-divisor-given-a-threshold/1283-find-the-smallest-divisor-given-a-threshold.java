class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = 0;
        for(int i=0;i<nums.length;i++){
            high = Math.max(high,nums[i]);
        }
        while(low <= high){
            int mid = low + (high - low)/2;
            if(ispossible(nums,threshold,mid)){
                high = mid-1;
            }
            else{
                low = mid +1;
            }
        }
        return low;
    }
    public boolean ispossible(int[] nums,int threshold,int mid){
        int count =0;
        for(int i=0;i<nums.length;i++){
            count += (nums[i]+mid -1)/mid; 
        }
        if(count <= threshold){
            return true;
        }
        return false;
    }
}