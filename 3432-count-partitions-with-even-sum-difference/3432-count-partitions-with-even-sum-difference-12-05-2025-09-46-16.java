class Solution {
    public int countPartitions(int[] nums) {
        int n = nums.length;
        int l = 0;
        int r = 0;
        int c = 0;
        for(int i = 0; i < n; i++){
            r += nums[i];
        }
        for(int i = 0; i < n-1; i++){
            l += nums[i];
            r -= nums[i];
            if((l-r) % 2 == 0) c++;
        }
        return c;
    }
}