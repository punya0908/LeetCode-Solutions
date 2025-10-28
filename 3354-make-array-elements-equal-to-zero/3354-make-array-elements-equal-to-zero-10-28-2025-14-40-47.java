class Solution {
    public int countValidSelections(int[] nums) {
        int count = 0, len = nums.length;
        int sum = 0, half = 0;
        for(int num : nums) sum += num;
        for(int i = 0; i < len; i++){
            half += nums[i];
            if(nums[i] == 0){
                if(2 * half == sum) count += 2;
                else if(Math.abs(2 * half - sum) == 1) count++;
            }
        }
        return count;
    }
}