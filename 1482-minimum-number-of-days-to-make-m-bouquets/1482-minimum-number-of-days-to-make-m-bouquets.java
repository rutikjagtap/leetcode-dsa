class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if((long)m*k > n){
            return -1;
        }
        int low =Integer.MAX_VALUE;
        int high = 0;
        for(int i=0;i<bloomDay.length;i++){
            high = Math.max(high,bloomDay[i]);
            low = Math.min(low,bloomDay[i]);
        }
        while(low <= high){
            int mid = low + (high - low)/2;
            if(ispossible(bloomDay,mid,m,k)){
                high = mid -1;
            }
            else{
                low = mid +1;
            }
        }
        return low;
    }
    public boolean ispossible(int[] bloomDay, int mid , int m,int k){
        int bouque = 0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i] <= mid){
                bouque++;
                if(bouque == k){
                    m--;
                    bouque = 0;
                }
            }
            else{
                bouque = 0;
            }
        }
        if(m <=0){
            return true;
        }
        return false;
    }
}