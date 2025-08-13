class Solution {
    boolean possible(int[] piles, int h, int hour){
        long count = 0;
        for(int pile : piles){
            count += (pile + hour -1)/hour;
        }
        return count <= h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0, ans = 0;
        for(int i : piles){
            if(i > high){
                high = i;
            }
        }
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(possible(piles, h, mid)){
                ans = mid;
                high = mid -1;
            } else {
                low = mid +1;
            }
        }
        return ans;
    }
}