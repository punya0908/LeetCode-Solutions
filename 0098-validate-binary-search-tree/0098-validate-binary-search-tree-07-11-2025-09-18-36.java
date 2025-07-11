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
    boolean flag = true;
    void check(TreeNode root, long min, long max){
        if(root == null) return;
        long num = root.val;
        if(num <= min || num >= max) flag = false;
        check(root.left, min, num);
        check(root.right, num, max);
    }
    public boolean isValidBST(TreeNode root) {
        check(root, Long.MIN_VALUE, Long.MAX_VALUE);
        return flag;
    }
}