class Solution {
    public int rob(int[] arr) {
        int n = arr.length;
        if(n == 1) return arr[0];
        if(n == 2) return Math.max(arr[0], arr[1]);
        arr[1] = Math.max(arr[0], arr[1]);
        for(int i = 2; i < n; i++){
            arr[i] = Math.max(arr[i-1], arr[i] + arr[i-2]);
        }
        return arr[n-1];
    }
}