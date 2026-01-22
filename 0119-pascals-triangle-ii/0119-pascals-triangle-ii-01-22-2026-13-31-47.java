class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i <= rowIndex; i++){
            List<Integer> res = new ArrayList<>();
            res.add(1);
            for(int j = 1; j <= i; j++){
                if(i == j) res.add(1);
                else res.add(ans.get(i-1).get(j) + ans.get(i-1).get(j-1));
            }
            ans.add(res);
        }
        return ans.get(rowIndex);
    }
}