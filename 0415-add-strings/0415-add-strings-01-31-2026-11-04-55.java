class Solution {
    public String addStrings(String num1, String num2) {
        int carry = 0;
        int ind1 = num1.length() - 1;
        int ind2 = num2.length() - 1;
        StringBuilder sb = new StringBuilder();
        while(ind1 >= 0 || ind2 >= 0){
            char c1 = '0';
            char c2 = '0';
            if(ind1 >= 0){
                c1 = num1.charAt(ind1);
                ind1--;
            }
            if(ind2 >= 0){
                c2 = num2.charAt(ind2);
                ind2--;
            }
            int num = (c1 - '0') + (c2 - '0');
            if(carry == 1){
                num += carry;
                carry = 0;
            }
            if((num / 10) != 0){
                carry = num / 10;
                num = num % 10;
            }
            sb.append((char)(num + '0'));
        }

        if(carry > 0){
            sb.append((char)(carry + '0'));
        }
        return sb.reverse().toString();
    }
}