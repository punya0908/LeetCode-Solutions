class Solution {
    public int gcd(int m, int n){
        if(n == 0) return m;
        return gcd(n, m%n);
    }
    public int findGCD(int[] nums) {
        int a = nums[0];
        int b = nums[0];
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > a) a = nums[i];
            if(nums[i] < b) b = nums[i];
        }
        return gcd(a, b);
    }
}