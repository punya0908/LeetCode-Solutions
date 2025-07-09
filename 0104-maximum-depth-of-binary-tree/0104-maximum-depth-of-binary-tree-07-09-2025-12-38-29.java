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
    int depth = 1;
    void help(TreeNode root, int d){
        if(root == null) return;
        d++;
        if(root.left == null && root.right == null) depth = (depth < d)? d : depth;
        help(root.left, d);
        help(root.right, d);
    }
    public int maxDepth(TreeNode root) {
        help(root, 0);
        return depth;
    }
}