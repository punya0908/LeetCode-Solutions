class Solution {
    private boolean[] isPrime = new boolean[60];
    private int bits(int n) {
        int count = 0;
        while(n>0){
            if(n%2 == 1) count ++;
            n >>= 1;
        }
        return count;
    }
    private void primes(int n){
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for(int i = 2; i*i < n; i++){
            if(isPrime[i] == true){
                for(int j = i*i; j < n; j += i) isPrime[j] = false;
            }
        }
    }
    public int countPrimeSetBits(int left, int right) {
        primes(58);
        int count = 0;
        for(int i = left; i <= right; i++){
            if(isPrime[bits(i)]) count++;
        }
        return count;
    }
}