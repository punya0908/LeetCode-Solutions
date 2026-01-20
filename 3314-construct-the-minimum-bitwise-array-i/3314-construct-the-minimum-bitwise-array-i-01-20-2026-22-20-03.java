class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int n = nums.size();
        int[] ans = new int[n];
        for(int i = 0; i < n; i++){
            int temp = nums.get(i);
            if((temp & 1) == 1){
                ans[i] = temp & ~(((temp + 1) & ~temp) >> 1);
            } else{
                ans[i] = -1;
            }
        }
        return ans;
    }
}