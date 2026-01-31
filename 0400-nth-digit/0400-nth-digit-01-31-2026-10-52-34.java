class Solution {
    public int findNthDigit(int n) {
        long digits = 1;
        long start = 1;
        long base = 9;
        long nn = n;
        while(nn > base * digits){
            nn -= (base * digits);
            base *= 10;
            start *= 10;
            digits++;
        }
        long num = start + (nn - 1) / digits;
        int index = (int)((nn - 1) % digits);
        return String.valueOf(num).charAt(index) - '0';
    }
}