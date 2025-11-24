class Solution {
    private void generate (int idx, char[] s, List<String> ans, int pre){
        if(idx == s.length){
            ans.add(new String(s));
            return;
        }
        if(pre != 0){
            s[idx] = '0';
            pre = 0;
            generate(idx + 1, s, ans, pre);
        }
        s[idx] = '1'; 
        pre = 1;
        generate(idx + 1, s, ans, pre);
    }
    public List<String> validStrings(int n) {
        char[] s = new char[n];
        List<String> ans = new ArrayList<>();
        generate(0, s, ans, 1);
        return ans;
    }
}