class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0, c = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 1){
                c++;
                if(c>= count){
                    count = c;
                }
            }
            else{
                // count = c;
                c = 0;
            }
        }
        return count;
    }
}