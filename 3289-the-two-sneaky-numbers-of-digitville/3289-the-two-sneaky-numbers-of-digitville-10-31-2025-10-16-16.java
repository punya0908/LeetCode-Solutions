class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int [] ans = new int[2];
        int k = 0;
        Set res = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            if(res.contains(nums[i]) && nums[i] != ans[k]) ans[k++] = nums[i];
            else res.add(nums[i]);
        }
        return ans;
    }
}