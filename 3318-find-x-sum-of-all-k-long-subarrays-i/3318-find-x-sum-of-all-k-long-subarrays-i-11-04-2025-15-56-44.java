class Solution {
    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int[] ans = new int[n-k+1];
        // int sum = 0;
        // for(int i = 0; i < k; i++){
        //     sum += nums[i];
        // }
        // for(int i = 0; i < n-k; i++){
        //     ans[i] = sum;
        //     sum -= nums[i];
        //     sum += nums[i+k];
        // }
        //     ans[n-k] = sum;
        // return ans;

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < k; i++) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
        }
        ans[0] = (getXSum(freqMap, x));
        int m = 1;

        for (int i = k; i < n; i++) {
            int out = nums[i - k];
            int in = nums[i];

            freqMap.put(out, freqMap.get(out) - 1);
            if (freqMap.get(out) == 0) {
                freqMap.remove(out);
            }

            freqMap.put(in, freqMap.getOrDefault(in, 0) + 1);

            ans[m++] = (getXSum(freqMap, x));
        }

        return ans;
    }

    private static int getXSum(Map<Integer, Integer> freqMap, int x) {
        // Create a max heap sorted by (freq desc, value desc)
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> (a[0] == b[0]) ? b[1] - a[1] : b[0] - a[0]
        );

        // Fill heap with frequency data
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            maxHeap.offer(new int[]{entry.getValue(), entry.getKey()});
        }

        // Collect the top x frequent elements
        Set<Integer> topElements = new HashSet<>();
        for (int i = 0; i < x && !maxHeap.isEmpty(); i++) {
            topElements.add(maxHeap.poll()[1]);
        }

        // Compute the sum of elements that are in topElements
        int sum = 0;
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (topElements.contains(entry.getKey())) {
                sum += entry.getKey() * entry.getValue();
            }
        }

        return sum;
    }
}