class Solution {
    public void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverseSubarray(arr, 0, n-k-1); 
        reverseSubarray(arr, n-k, n-1); 
        reverseSubarray(arr, 0, n-1); 
    }
    public static void reverseSubarray(int[] arr, int start, int end) {
        if (arr == null || start < 0 || end >= arr.length || start >= end) {
            return;
        }

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}