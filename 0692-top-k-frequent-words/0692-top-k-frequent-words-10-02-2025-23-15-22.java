class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        List<String> ans = new ArrayList<>();;
        Map<String, Integer> m = new HashMap<>();
        for (String word : words) {
            m.put(word, m.getOrDefault(word, 0) + 1);
        }
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(m.entrySet());
        entries.sort((a, b) -> {
    if (!a.getValue().equals(b.getValue())) {
        return b.getValue() - a.getValue();  // Rule 1: higher frequency first
    } else {
        return a.getKey().compareTo(b.getKey()); // Rule 2: alphabetical if tie
    }
});
        for(int i = 0; i < k && i < entries.size(); i++){
            ans.add(entries.get(i).getKey());
        }
        return ans;
    }
}