class Solution {
    public int mySqrt(int x) {
        if (x < 2) return x;
        long ans = 0, low = 0, high = x;
            while(high >= low){
                long mid = low + (high - low)/2;
                if((long)mid*mid == x){
                    System.gc();
                    ans = mid;
                    return (int)ans;
                }
                else if((long)mid*mid < x){
                    ans = mid;
                    low = mid + 1;
                }
                else high = mid - 1;
            }
            System.gc();
            return (int)ans;
    }
}