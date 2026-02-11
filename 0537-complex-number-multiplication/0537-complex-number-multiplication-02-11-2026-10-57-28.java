class Solution {
    public String complexNumberMultiply(String num1, String num2) {
        StringBuilder sb = new StringBuilder();

        int plusIndex = num1.indexOf('+');
        String realStr = num1.substring(0, plusIndex);
        String imagStr = num1.substring(plusIndex + 1, num1.length() - 1);
        int a = Integer.parseInt(realStr);
        int b = Integer.parseInt(imagStr);

        plusIndex = num2.indexOf('+');
        realStr = num2.substring(0, plusIndex);
        imagStr = num2.substring(plusIndex + 1, num2.length() - 1);
        int c = Integer.parseInt(realStr);
        int d = Integer.parseInt(imagStr);

        sb.append((a*c) - (b*d)); // real
        sb.append('+');
        sb.append((a*d) + (b*c)); // img
        sb.append('i');
        
        return sb.toString();
    }
}