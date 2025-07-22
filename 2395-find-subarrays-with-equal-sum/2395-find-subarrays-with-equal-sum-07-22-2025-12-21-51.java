class Solution {
    public boolean findSubarrays(int[] nums) {
        HashSet<Integer> has = new HashSet<>();
        for(int i = 0; i < nums.length -1; i++){
            has.add(nums[i] + nums[i+1]);
        }
        return has.size() <= nums.length - 2;
    }
}