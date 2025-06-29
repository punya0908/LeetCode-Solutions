class Solution {
    public int firstMissingPositive(int[] nums) {
        int ans = 1;
        int i = 0;
        int n = nums.length;
        while(i < n){
            // if(nums[i] < 1){
            //     int temp = nums[i];
            //     nums[i] = nums[n-1];
            //     nums[n-1] = temp;
            //     n--;
            // } else {
                int corr = nums[i]-1;
                if(nums[i] > 0 && nums[i] <= n && nums[corr] != nums[i]){
                    int temp = nums[i];
                    nums[i] = nums[corr];
                    nums[corr] = temp;
                } else i++;
            // }
        }
        for(i = 0; i < n; i++){
            if(nums[i] == ans){
                ans++;
            }
        }
        return ans;
    }
}