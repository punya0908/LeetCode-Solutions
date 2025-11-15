class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int [] pre = new int [n+1];
        pre[0] = -1;
        for(int i = 0; i < n; i++){
            if(i == 0 || (i > 0 && s.charAt(i-1) == '0')){
                pre[i+1] = i;
            } else {
                pre[i+1] = pre[i];
            }
        }
        int res = 0;
        for(int i = 1; i <= n; i++){
            int c1 = s.charAt(i-1) == '0' ? 1 : 0;
            int j = i;
            while(j > 0 && c1 * c1 <= n){
                int c2 = (i - pre[j]) - c1;
                if(c1 * c1 <= c2){
                    res += Math.min(j-pre[j], c2-c1*c1+1);
                }
                j = pre[j];
                c1++;
            }
        }
        return res;
    }
}