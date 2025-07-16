class Solution {
    boolean check(int[] nums, int m){
        int n = nums.length;
        boolean[][] dp = new boolean[n+1][m+1];
        for(int i = 0; i <= n; i++) dp[i][0] = true;
        for(int i = 1; i <= n; i++){
            for(int j = 0; j <= m; j++){
                if(nums[i-1] > j){
                    dp[i][j] = dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]];
                }
            }
        }
        // if(dp[n][m] > 0) return true;
        // return false;
        return dp[n][m];
    }
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i : nums){
            sum += i;
        }
        if(sum%2 == 1) return false;
        return check(nums, sum/2);
    }
}