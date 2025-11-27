class Solution {
    public int missingNumber(int[] nums) {
        // --- this can be another way ---
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
        }
        return ((nums.length+1)*nums.length/2)-sum;
    }
}