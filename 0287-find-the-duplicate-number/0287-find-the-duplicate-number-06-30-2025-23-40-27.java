class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length, i = 0, temp = 0;
        while(i < n){
            int correct = nums[i]-1;
            if(nums[i] != nums[correct]){
                temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            } else i++;
        }
        for(i = 0; i < n; i++){
            if(i+1 != nums[i]){
                return nums[i];
            }
        }
        return 0;
    }
}