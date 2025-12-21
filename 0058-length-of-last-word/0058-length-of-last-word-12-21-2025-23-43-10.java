class Solution {
    public int lengthOfLastWord(String s) {
        int n = s.length();
        int c = 0;
        while(s.charAt(n-1) == ' '){
            n--;
        }
        for(int i = n-1; i >= 0; i--){
            if(s.charAt(i) != ' '){
                c++;
            } else break;
        }
        return c;
    }
}