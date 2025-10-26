class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int su = 0;
        for(int i = 0; i < n; i++){
            sum += nums[i];
        }
        if(sum-nums[0] == 0)
            return 0;
        for(int i = 0; i < n; i++){
            sum -= nums[i];
            if(sum == su)
                return i;
            su += nums[i];
        }
        return -1;
    }
}