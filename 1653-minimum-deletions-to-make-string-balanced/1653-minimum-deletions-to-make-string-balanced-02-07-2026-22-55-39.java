class Solution {
    public int minimumDeletions(String s) {
        int co = 0;  
        int del = 0;

        for (char c : s.toCharArray()) {
            if (c == 'b') {
                co++;
            } else {
                del = Math.min(del + 1, co);
            }
        }
        return del;
    }
}