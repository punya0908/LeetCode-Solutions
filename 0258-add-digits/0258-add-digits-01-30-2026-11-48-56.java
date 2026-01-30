class Solution {
    public int addDigits(int n) {
        while(n > 9){
            int x = 0;
            while(n > 0){
                x += n % 10;
                n /= 10;
            }
            n = x;
        }
        return n;
    }
}