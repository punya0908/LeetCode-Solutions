class Solution {
    public boolean checkEqualPartitions(int[] nums, long target) {
        return dfs(0,1,1,nums, target);
    }

    private boolean dfs(int idx, long p1, long p2, int[] nums, long rem) {
        if(p1 > rem || p2 > rem) return false;
        if(idx == nums.length) return p1 == rem && p2 == rem;
        boolean a = dfs(idx+1, p1*nums[idx], p2, nums, rem);
        boolean b = dfs(idx+1, p1, p2*nums[idx], nums, rem);
        return a || b;
    }
}
