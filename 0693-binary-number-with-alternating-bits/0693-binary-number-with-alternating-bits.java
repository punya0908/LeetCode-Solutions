class Solution {
    public boolean hasAlternatingBits(int n) {
        String bi = Integer.toBinaryString(n);
        char[] ch = bi.toCharArray();
        int len = ch.length;
        if(ch[0] == '1'){
            for(int i = 0; i < len; i++){
                if((i % 2 == 0 && ch[i] == '1') || (i % 2 == 1 && ch[i] == '0')) continue;
                else return false;
            }
        } else {
            for(int i = 0; i < len; i++){
                if((i % 2 == 0 && ch[i] == '0') || (i % 2 == 1 && ch[i] == '1')) continue;
                else return false;
            }
        }
        return true;
    }
}