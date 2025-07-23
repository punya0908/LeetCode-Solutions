class Solution {
    public boolean isValid(String s) {
        Stack<Character> par = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '[' || s.charAt(i) == '{' || s.charAt(i) == '('){
                par.push(s.charAt(i));
            } else {
                if(!par.empty() && ((s.charAt(i) == ']' && par.peek() == '[') || (s.charAt(i) == '}' && par.peek() == '{') || (s.charAt(i) == ')' && par.peek() == '('))){
                    par.pop();
                } else return false;
            }
        }
        return par.empty();
    }
}