class Solution {
    public void sortColors(int[] nums) {
        // we can also do count sort
        // low should be at the end of 0
        // high should be at the end of 1
        // mid should be at the start of 2
        int low = 0, mid = 0, high = nums.length-1;
        while(mid <= high){
            if(nums[mid] == 0){
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            } else if(nums[mid] == 2){
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;
                high--;
            } else mid++;
        }
    }
}