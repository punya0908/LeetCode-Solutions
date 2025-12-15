class Solution {
    public long getDescentPeriods(int[] prices) {
        int n = prices.length;
        long count = n;
        int c = 0;
        for(int i = 1; i < n; i++){
            if(prices[i-1] - 1 == prices[i]){
                c++;
                count += c;
            } else {
                c = 0;
            }
        }
        return count;
    }
}