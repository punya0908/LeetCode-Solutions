class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> char_to_last_seen_index = new HashMap<>();
        int left = 0, right = 0;
        int max_length = 0;
        while (right < s.length()) {
            char new_char = s.charAt(right);
            if (char_to_last_seen_index.getOrDefault(new_char, -1) >= left) {
                left = char_to_last_seen_index.get(new_char) + 1;
            }
            char_to_last_seen_index.put(new_char, right);
            max_length = Math.max(max_length, right - left + 1);
            right++;
        }
        return max_length;
    }
}