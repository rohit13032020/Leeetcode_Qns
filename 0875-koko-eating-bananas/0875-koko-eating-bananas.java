class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 1;

        for(int pile : piles) {
            high = Math.max(high, pile);
        }

        int result = high;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            long ans = Helper(piles, mid);

            if(ans <= h) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }

    private long Helper(int[] piles, int mid) {
        long hours_time = 0;

        for(int pile : piles) {
            hours_time += pile / mid;

            if(pile % mid != 0) {
                hours_time++;
            }
        }

        return hours_time;
    }
}