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
    public int count = 0;
    void help(TreeNode root){
        if(root == null) return;
        count++;
        help(root.left);
        help(root.right);
    }
    public int countNodes(TreeNode root) {
        // int count = 0;
        help(root);
        return count;
    }
}