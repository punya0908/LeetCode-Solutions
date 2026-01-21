class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int count = 1;
        int check = nums[0];
        int j = 1;
        for(int i = 1; i < n; i++){
            if(nums[i] != check){
                check = nums[i];
                nums[j++] = nums[i];
                count++;
            }
        }
        return count;
    }
}