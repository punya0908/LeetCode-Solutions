class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int nn = nums.size();
        int[] ans = new int[nn];
        for(int i = 0; i < nn; i++){
            int n = nums.get(i);
            if((n & 1) == 1){
                ans[i] = n & ~(((n + 1) & ~n) >> 1);
            } else{
                ans[i] = -1;
            }
        }
        return ans;
    }
}