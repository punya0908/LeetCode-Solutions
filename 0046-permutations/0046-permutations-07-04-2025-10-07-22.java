class Solution {
    void fun(int[] nums, ArrayList<List<Integer>> res, ArrayList<Integer> temp, int start){
        if(temp.size() == nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i = 0; i < nums.length; i++){
            if(temp.contains(nums[i])) continue;
            temp.add(nums[i]);
            fun(nums, res, temp, i+1);
            temp.remove(temp.size()-1);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        ArrayList<List<Integer>> res = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        fun(nums, res, temp, 0);
        return res;
    }
}