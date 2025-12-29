class Solution {
    private void fun(List<List<Integer>> res, List<Integer> temp, int[] nums, int target, int start){
        if (target < 0) return;
        if (target == 0) {
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i = start; i < nums.length; i++){
            temp.add(nums[i]);
            fun(res, temp, nums, target - nums[i], i);
            temp.remove(temp.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        ArrayList<List<Integer>> res = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        fun(res, temp, candidates, target, 0);
        return res;
    }
}