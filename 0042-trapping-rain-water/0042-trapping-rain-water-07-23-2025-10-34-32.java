class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int h = 0;
        for(int i = 0; i < n; i++){
            h = Math.max(h, height[i]);
            left[i] = h;
        }
        h = 0;
        for(int i = n-1; i >= 0; i--){
            h = Math.max(h, height[i]);
            right[i] = h;
        }
        h = 0;
        for(int i = 0; i < n; i++){
            h += Math.min(left[i], right[i]) - height[i];
        }
        return h;
    }
}