class Solution {
    public int countCollisions(String s) {
        int n = s.length();
        int c = 0;
        if(n == 1) return 0;
        int left = 0, right = n-1;
        while (left<right && s.charAt(left)=='L') left++;
        while (left<right && s.charAt(right)=='R') right--;
        if(right <= left) return 0;
        for(int i = left; i <= right; i++){
            if(s.charAt(i) != 'S') c++;
        }
        return c;
    }
}
