class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int n = nums.length;
        int res = 0;

        var map = new HashMap<Integer, Integer>();
        int asd = 0;
        int start = 0;

        for (int end = 0; end < n; end++) {
            int count = map.merge(nums[end], 1, Integer::sum);
            if (count > k) asd++;

            while (asd > 0) {
                int num = nums[start++];
                map.merge(num, -1, (prev, curr) -> prev == 1 ? null : prev + curr);

                if (num == nums[end]) asd--;
            }

            int size = end - start + 1;
            if (size > res) res = size;
        }

        return res;
    }
}