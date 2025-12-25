class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> has = new HashMap<>();
        int[] arr = new int[2];
        for(int i = 0; i < nums.length; i++){
            int n = target - nums[i];
            if(has.containsKey(n)){
                arr[0] = i;
                arr[1] = has.get(n);
                return arr;
            } else {
                has.put(nums[i], i);
            }
        }
        return arr;
    }
}