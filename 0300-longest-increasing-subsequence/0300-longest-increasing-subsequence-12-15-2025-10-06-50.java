class Solution {
    public int lengthOfLIS(int[] nums) {
        int ans = 0;
        int[] dp = new int[2501];
        Arrays.fill(dp, -1);
        for(int i = 0; i < nums.length; i++){
            ans = Math.max(ans, fun(i, nums, dp));
        }
        return ans;
    }
    private int fun(int ix, int[] nums, int[] dp){
        if(dp[ix] != -1) return dp[ix];
        int maz = 1;
        for(int i = ix - 1; i >= 0; i--){
            if(nums[i] < nums[ix]){
                int len = 1 + fun(i, nums, dp);
                maz = Math.max(maz, len);
            }
        }
        return dp[ix] = maz;
    }
}