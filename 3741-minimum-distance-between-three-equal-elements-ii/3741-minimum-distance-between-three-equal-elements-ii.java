class Solution {
    public int minimumDistance(int[] nums) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.putIfAbsent(nums[i], new ArrayList<>());
            map.get(nums[i]).add(i);

        }
        int ans=Integer.MAX_VALUE;
        for(ArrayList<Integer> list: map.values()){
            if(list.size()>=3){
                for(int i=0;i+2<list.size();i++){
                ans=Math.min(ans,2 *(list.get(i+2)-list.get(i)));
                }
            }
        }
        if(ans==Integer.MAX_VALUE) return -1;
        return ans;
    }
}