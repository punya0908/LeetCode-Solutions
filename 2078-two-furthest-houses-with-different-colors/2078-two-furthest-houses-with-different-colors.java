class Solution {
    public int maxDistance(int[] arr) {
        int n = arr.length;
        int l = 0, r = 0;
        for(int i = 0; i < n; i++){
            if(arr[i] != arr[n - 1]){
                l = i;
                break;
            }
        }
        for(int i = n - 1; i >= 0; i--){
            if(arr[i] != arr[0]){
                r = i;
                break;
            }
        }
        return Math.max(n - l - 1, r);
    }
}