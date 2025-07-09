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
    boolean exist = false;
    void fun(int s, TreeNode root, int targetSum){
        if(root == null) return;
        s = root.val + s;
        if(root.left == null && root.right == null){
            if(s == targetSum) exist = true;
        }
        fun(s, root.left, targetSum);
        fun(s, root.right, targetSum);
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        fun(0, root, targetSum);
        return exist; 
    }
}