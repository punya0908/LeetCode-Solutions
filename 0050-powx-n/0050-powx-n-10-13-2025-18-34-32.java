class Solution {
    public double myPow(double x, int n) {
        if(n == 0) return 1.0;
        long e = n;
        double ans = 1;
        if(e < 0) e = -e;
        while(e > 0){
            if(e % 2 == 1){
                ans = ans*x;
                e--;
            } else{
                x = x*x;
                e /= 2;
            }
        }
        if(n > 0) return ans;
        else return 1.0/ans;
    }
}