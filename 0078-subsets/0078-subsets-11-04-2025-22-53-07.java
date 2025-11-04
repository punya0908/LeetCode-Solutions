class Solution {
    void func(int[] nums, int start, ArrayList<Integer> temp, ArrayList<List<Integer>> res){
        res.add(new ArrayList<>(temp));
        for(int i = start; i < nums.length; i++){
            temp.add(nums[i]);
            func(nums, i +1, temp, res);
            temp.remove(temp.size() -1);
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        ArrayList<List<Integer>> res = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        func(nums, 0, temp, res);
        return res; 
    }
}