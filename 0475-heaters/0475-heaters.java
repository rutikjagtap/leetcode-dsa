class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        int ans = 0;
        for(int house : houses){
            int dists = Integer.MAX_VALUE;
            for(int heater : heaters){
                int dist = house - heater;
                dist = Math.abs(dist);
                dists = Math.min(dists,dist);
            }
            ans = Math.max(ans,dists);
        }
        return ans;
    }
}