class Solution {
    public int kthGrammar(int n, int k) {
        boolean flip = false;
        while(n > 1){
            int half = 1 << (n - 2);
            if(k > half){
                flip = !flip;
                k -= half;
            }
            n--;
        }
        return flip ? 1 : 0;
    }
}