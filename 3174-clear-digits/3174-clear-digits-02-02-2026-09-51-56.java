class Solution {
    public String clearDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()){
            if(Character.isLetter(c)){
                sb.append(c);
            } else{
                sb.delete(sb.length() - 1, sb.length());
            }
        }
        return sb.toString();
    }
}