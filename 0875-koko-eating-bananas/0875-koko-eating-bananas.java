class Solution {
    boolean possible(int[] piles, int h, int hour){
        int count = 0;
        for(int pile : piles){
            count += Math.ceil(pile*1.0/hour);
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
            int mid = (low + high)/2;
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