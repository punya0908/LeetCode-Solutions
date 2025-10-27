class Solution {
    public int[] closestPrimes(int left, int right) {
        int[] ans = new int[2];
        ans[0] = -1;
        ans[1] = -1;
        boolean[] isPrime = new boolean[right+1]; 
        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;
        for(int i = 2; i*i <= right; i++){
            if(isPrime[i] == true){
                for(int j = i*i; j <= right; j += i) isPrime[j] = false;
            }
        }
        int prev = -1;
        int diff = right - left + 1;
        for(int i = left; i <= right; i++){
            if(isPrime[i]){
                if(prev != -1){
                    int d = i - prev;
                    if(d < diff){
                        diff = d;
                        ans[0] = prev;
                        ans[1] = i;
                    }
                }
                prev = i;
            }
        }
        return ans;
    }
}