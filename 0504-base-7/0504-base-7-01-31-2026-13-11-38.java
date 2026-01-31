class Solution {
    public String convertToBase7(int num) {
        StringBuilder sb = new StringBuilder();
        if(num == 0) sb.append(0);
        boolean neg = false;
        if(num < 0){
            num *= -1;
            neg = true;
        }
        while(num > 0){
            sb.append(num % 7);
            num /= 7;
        }
        if(neg) sb.append("-");
        return sb.reverse().toString();
    }
}