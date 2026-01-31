class Solution {
    public int arrangeCoins(int n) {
        int l = 0;
        int r = n;
        while(l <= r){
            int mid = l + (r-l)/2;
            long pro = (long) mid*(mid+1)/2;
            if(pro <= n){
                l = mid + 1; 
            } else{
                r = mid - 1;
            }
        }
        return r;
    }
}