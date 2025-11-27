class Solution {
    public int missingNumber(int[] nums) {
        // cyclic sort
        int temp = 0, i = 0, n = nums.length, index = 0;
        while(i < n){
            if(nums[i] < n && nums[i] != i){
                index = nums[i];
                
                temp = nums[i];
                nums[i] = nums[index];
                nums[index] = temp;
            } else i++;
        }
        for(i = 0; i < nums.length; i++){
            if(nums[i] != i){
                return i;
            }
        }
        return nums.length;
        // --- this can be another way ---
        // int sum = 0;
        // for(int i = 0; i < nums.length; i++){
        //     sum += nums[i];
        // }
        // return ((nums.length+1)*nums.length/2)-sum;
    }
}