class Solution {
    public String makeLargestSpecial(String s) {
        if (s.isEmpty()) return "";
        List<String> specials = new ArrayList<>();
        int count = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            count += s.charAt(i) == '1' ? 1 : -1;
            if (count == 0) {
                String inner = s.substring(start + 1, i);
                specials.add("1" + makeLargestSpecial(inner) + "0");
                start = i + 1;
            }
        }
        specials.sort((a, b) -> b.compareTo(a));
        return String.join("", specials);
    }
}

