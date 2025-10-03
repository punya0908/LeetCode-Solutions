class Solution {
    public String subStrHash(String s, int power, int modulo, int k, int hashValue) {
        long h = 0, pk = 1; 
        String ans = "";
        int n = s.length();
        for(int i = 1; i < k; i++){
            pk = (pk * power) % modulo;
        }
        for(int i = n-1; i >= n-k; i--){
            h = ((h*power) % modulo + s.charAt(i) - 'a' + 1) % modulo;
        }
        if(h == hashValue) ans = s.substring(n-k, n);
        for(int i = n-1-k; i >= 0; i--){
           h = ((h - ((s.charAt(i + k) - 'a' + 1) * pk) % modulo + modulo) % modulo);
            h = (h * power + (s.charAt(i) - 'a' + 1)) % modulo;
            if(h == hashValue) ans = s.substring(i, i + k);
        }
        return ans;
    }
}