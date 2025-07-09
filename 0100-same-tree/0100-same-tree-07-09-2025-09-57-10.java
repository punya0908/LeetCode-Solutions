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
    boolean help(TreeNode p, TreeNode q){
        if(q == null && p == null) return true;
        if(p == null || q == null) return false;
        if(p.val != q.val) return false;
        return help(p.left, q.left) && help(p.right, q.right);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(help(p, q)){
            return true;
        } else return false;
    }
}