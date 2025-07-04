class Solution {
    void fun(String ans, ArrayList<String> res, int open, int close, int n){
        if(close == n) res.add(ans);
        if(open < n) fun(ans+"(", res, open+1, close, n);
        if(open > close) fun(ans+")", res, open, close+1, n);
    }
    public List<String> generateParenthesis(int n) {
        ArrayList<String> res = new ArrayList<>();
        fun("", res, 0, 0, n);
        return res;
    }
}