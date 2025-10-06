class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) return 0;
        Map<Integer, Integer> m = new HashMap<>();
        for(int x : nums) m.put(x, m.getOrDefault(x, 0) + 1);
        int ans = 0;
        for(Map.Entry<Integer, Integer> entry : m.entrySet()){
            int key = entry.getKey();
            int count = entry.getValue();
            if(k == 0){
                if(count > 1) ans++;
            } else if(m.containsKey(key + k)) ans++;
        }
        return ans;
    }
}