class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        if(n == 0) return 1;
        int ans = 10;
        int uni = 9;
        int ava = 9;
        for(int i = 2; i <= n && ava > 0; i++){
            uni *= ava;
            ans += uni;
            ava--;
        }
        return ans;
    }
}