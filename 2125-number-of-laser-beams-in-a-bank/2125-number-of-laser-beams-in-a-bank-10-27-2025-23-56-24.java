class Solution {
    public int numberOfBeams(String[] bank) {
        int m = bank.length;
        int n = bank[0].length();
        int ans = 0, c = 0;
        int up = 0, low = 0;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(bank[i].charAt(j) == '1') c++;
            }
            if(c > 0){
                up = low;
                low = c;
                ans += up*low;
            }
            c = 0;
        }
        return ans;
    }
}