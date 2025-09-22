class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        nums[n-1] = 0;
        int reached = n-1;
        for(int i = n-1; i >= 0; i--){
            if(nums[i] + i >= reached)
            reached = i;
        }

        if(reached == 0) return true;
        else return false;
    }
}