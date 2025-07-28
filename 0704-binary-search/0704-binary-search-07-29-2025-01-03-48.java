class Solution {
    public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        while(high >= low){
            int mid = (low + high)/2;
            if(nums[mid] == target){
                System.gc();
                return mid;
            }
            else if(nums[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        System.gc();
        return -1;
    }
}