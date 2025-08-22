class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int i = 0;
        int n = nums.length;
        while(i < n){
            int corr = nums[i] -1;
            if(nums[i] != nums[corr]){
                int temp = nums[i];
                nums[i] = nums[corr];
                nums[corr] = temp;
            } else i++;
        }
        List<Integer> arr = new ArrayList<>();
        for(i = 0; i < n; i++){
            if(nums[i] != i + 1){
                arr.add(i + 1);
            }
        }
        return arr;
    }
}