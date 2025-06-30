class Solution {
    boolean canShip (int[] weights, int days, int carry){
        int sum = 0, day = 1;
        for(int i : weights){
            if(sum + i <= carry){
                sum += i;
            }else{
                day++;
                sum = i;
            }
        }
        return day <= days;

    }

    public int shipWithinDays(int[] weights, int days) {
        int max = 0, sum = 0;
        for(int i : weights){
            if(i > max) max = i;
            sum += i;
        }
        while (max < sum) {
            int mid = max + (sum - max) / 2;
            if (canShip(weights, days, mid)) {
                sum = mid;
            } else {
                max = mid + 1;
            }
        }
        return max;        
    }
}