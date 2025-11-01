class Solution {
    public int mySqrt(int x) {
        if (x < 2) return x;
        double m = x;
        double precision = 1e-10;
        while (true) {
            double root = 0.5 * (m + x / m);
            if (Math.abs(root - m) < precision)
                break;
            m = root;
        }
        return (int)m;
    }
}