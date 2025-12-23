class Solution {
    public int countHillValley(int[] nums) {
        int n = nums.length;
        int i = 1;
        while(i < n - 1){
            if(nums[i] == nums[i-1]){
                i++;
            } else break;
        }
        boolean check = nums[i] > nums[i-1];
        int count = 0;
        while(i < n){
            if(nums[i] == nums[i-1]){
                i++;
                continue;
            }
            else if(check){
                if(nums[i] < nums[i-1]){
                    count++;
                    check = !check;
                }
            }
            else{
                if(nums[i] > nums[i-1]){
                    count++;
                    check = !check;
                }
            }
            i++;
        }
        return count;
    }
}