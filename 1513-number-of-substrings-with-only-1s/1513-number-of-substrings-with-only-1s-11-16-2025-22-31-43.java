class Solution {
    public int numSub(String s) {
        final int MODULO = 1000000007;
        long k = 0;
        long ans = 0;
        int n = s.length();
        for(int i = 0; i < n; i++){
            if(s.charAt(i) == '1'){
                k++;
            } else{
                ans += (k*(k+1))/2;
                ans %= MODULO;
                k = 0;
            }
        }
        ans += (k*(k+1))/2;
        ans %= MODULO;
        return (int) ans;
    }
}