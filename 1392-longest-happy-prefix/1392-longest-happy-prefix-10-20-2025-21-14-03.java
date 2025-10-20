class Solution {
    public String longestPrefix(String s) {
        int n = s.length();
        int[] lp = new int[n];
        int len = 0;
        int i = 1;
        while(i < n){
            if(s.charAt(i) == s.charAt(len)){
                lp[i] = ++len;
                i++;
            } else{
                if(len != 0) len = lp[len - 1];
                else{
                    lp[i] = 0;
                    i++;
                }
            }
        }
        return s.substring(0, lp[n - 1]);
    }
}