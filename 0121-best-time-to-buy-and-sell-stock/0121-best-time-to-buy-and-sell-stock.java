class Solution {
    public int maxProfit(int[] prices) {
        int curr = prices[0];
        int maxv = 0;
        for(int i=0;i<prices.length;i++){
            if(curr > prices[i]){
                curr = prices[i];
            }
            int sum = prices[i] - curr;
            maxv = Math.max(maxv,sum);
        }
        return maxv;
    }
}