import java.math.BigInteger;
class Solution {
    public int smallestRepunitDivByK(int k) {
        if (k % 2 == 0 || k % 5 == 0) return -1;
        if(k == 1) return 1;
        int n = 1;
        // for(int i = 1; i <= k; i++){
        //     n = (n*10 + 1) % k;
        //     if(n == 0) return i;
        // }
        int len = 1;
        while(n != 0){
            n = (n*10+1)%k;
            len++;
        }
        return len;
    }
}