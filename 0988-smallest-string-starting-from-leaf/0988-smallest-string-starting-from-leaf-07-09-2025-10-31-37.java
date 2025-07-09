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
    // we can also do this using BST or BFS
    String res = "~";
    void fun(String s, TreeNode root){
        if(root == null) return;
        s = (char) (root.val + 'a') + s;
        if(root.left == null && root.right == null){
            if(s.compareTo(res) < 0) res = s;
        }

        fun(s, root.left);
        fun(s, root.right);
    }
    public String smallestFromLeaf(TreeNode root) {
        fun("", root);
        return res;
    }
}