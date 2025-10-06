class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) return 0;
        Map<Integer, Integer> m = new HashMap<>();
        for(int x : nums) m.put(x, m.getOrDefault(x, 0) + 1);
        int ans = 0;
        if (k == 0) {
            for (int count : m.values()) {
                if (count > 1) {
                    ans++;
                }
            }
        } else {
            for (int num : m.keySet()) {
                if (m.containsKey(num + k)) {
                    ans++;
                }
            }
        }
        return ans;
    }
}