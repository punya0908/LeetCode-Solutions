class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int max = 0;
        int mini = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if(prices[i] < mini){
                mini = prices[i];
            } else {
                max = Math.max(max, prices[i] - mini);
            }
        }
        return max;
    }
}