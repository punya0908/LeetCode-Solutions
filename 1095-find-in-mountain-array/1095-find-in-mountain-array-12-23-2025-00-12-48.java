/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray Arr) {
        int n = Arr.length();
        int low = 0;
        int high = n - 1;
        int peak = -1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (Arr.get(mid) < Arr.get(mid + 1)) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        peak = low;
        low = 0;
        high = peak;
        while(low <= high){
            int mid = (high + low)/2;
            int val = Arr.get(mid);
            if(val == target){
                return mid;
            } else if(val < target){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        low = peak + 1;
        high = n-1;
        while(low <= high){
            int mid = (high + low)/2;
            int val = Arr.get(mid);
            if(val == target){
                return mid;
            } else if(val > target){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}