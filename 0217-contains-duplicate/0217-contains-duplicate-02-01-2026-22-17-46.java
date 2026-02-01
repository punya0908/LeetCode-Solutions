import java.util.Arrays;
class Solution {
    public boolean containsDuplicate(int[] nums) {
     for(int i=0;i<nums.length;i++){
            int k=nums[i],j=i-1;
            while(j>=0&&nums[j]>k){
                nums[j+1]=nums[j];
                j--;
            }
            if(j>=0&&nums[j]==k){
                return true;
            }
            nums[j+1]=k;
        }
      return false;
    
    }
}