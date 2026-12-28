
class Solution {
    public int findRadius(int[] houses, int[] heaters) {

        Arrays.sort(heaters);

        int ans = 0;

        for (int house : houses) {

            int low = 0;
            int high = heaters.length - 1;

            // Find first heater >= house
            while (low <= high) {

                int mid = low + (high - low) / 2;

                if (heaters[mid] < house) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            // low is the first heater >= house
            int right = Integer.MAX_VALUE;
            int left = Integer.MAX_VALUE;

            if (low < heaters.length) {
                right = heaters[low] - house;
            }

            if (low > 0) {
                left = house - heaters[low - 1];
            }

            int nearest = Math.min(left, right);

            ans = Math.max(ans, nearest);
        }

        return ans;
    }
}
