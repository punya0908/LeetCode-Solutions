/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    TreeNode help(int[] nums, int min, int max){
        if(min >= max) return null;
        TreeNode root = new TreeNode(nums[min + (max-min)/2]);
        root.left = help(nums, min, min + ((max-min)/2));
        root.right = help(nums, min + ((max-min)/2)+1, max);
        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        TreeNode root = help(nums, 0, nums.length);
        return root;
    }
}