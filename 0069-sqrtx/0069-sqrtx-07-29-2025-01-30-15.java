class Solution {
    public int mySqrt(int x) {
        int ans = 0;
            long low = 1, high = x;
            while(high >= low){
                long mid = (low + high)/2;
                if((long)mid*mid == x){
                    System.gc();
                    return (int)mid;
                }
                else if((long)mid*mid < x){
                    ans = (int)mid;
                    low = mid + 1;
                }
                else high = mid - 1;
            }
            System.gc();
            return ans;
    }
}