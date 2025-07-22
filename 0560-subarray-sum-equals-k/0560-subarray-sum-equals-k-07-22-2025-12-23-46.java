class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> has = new HashMap<>();
        has.put(0,1);
        int sum = 0, count = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            if(has.containsKey(sum-k)){
                count += has.get(sum-k);
            }
            has.put(sum, has.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}