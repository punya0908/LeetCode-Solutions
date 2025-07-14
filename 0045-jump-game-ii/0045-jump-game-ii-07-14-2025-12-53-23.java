class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int farthest = 0, jump = 0, stop = 0;
        for(int i = 0; i < n-1; i++){
            farthest = Math.max(farthest, nums[i] + i);
            if(i == stop){
                jump++;
                stop = farthest;
            }
        }
        return jump;
    }
}