class Solution {
    public int smallestNumber(int n) {
        if(n < 2) return 1;
        if(n < 4) return 3;
        if(n < 8) return 7;
        if(n < 16) return 15;
        if(n < 32) return 31;
        if(n < 64) return 63;
        if(n < 128) return 127;
        if(n < 256) return 255;
        if(n < 512) return 511;
        if(n < 1024) return 1023;
        return 0;
    }
}