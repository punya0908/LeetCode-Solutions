class Solution {
    static boolean isPrime(int n) {
        if(n <= 1) return false;
        if(n <= 3) return true;
        if(n % 2 == 0 | n % 3 == 0) return false;
        for(int i = 5; i*i <= n; i += 6){
            if(n % i == 0 || n % (i+2) == 0) return false;
        }
        return true;
    }
    public int maximumPrimeDifference(int[] nums) {
        int n = nums.length;
        int l = 0;
        int r = n-1;
        for(int i = 0; i < n; i++){
            if(isPrime(nums[i])){
                l = i;
                break;
            }
        }
        for(int i = n-1; i >=0; i--){
            if(isPrime(nums[i])){
                r = i;
                break;
            }
        }
        return r-l;
    }
}