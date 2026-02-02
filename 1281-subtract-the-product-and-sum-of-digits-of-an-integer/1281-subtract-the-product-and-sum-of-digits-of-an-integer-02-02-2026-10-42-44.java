class Solution {
    private int sum(int n){
        int x = 0;
        while(n > 0){
            x += (n % 10);
            n /= 10;
        }
        return x;
    }
    private int prod(int n){
        int x = 1;
        while(n > 0){
            x *= (n % 10);
            n /= 10;
        }
        return x;
    }
    public int subtractProductAndSum(int n) {
        return prod(n) - sum(n);
    }
}