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
    void fun(List<String> temp, String s, TreeNode root){
        if(root == null) return;
        s += root.val;
        if(root.left == null && root.right == null) temp.add(s);
        else s += "->";
        fun(temp, s, root.left);
        fun(temp, s, root.right);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        // List<List<String>> res = new ArrayList<>();
        List<String> temp = new ArrayList<>();
        String s = "";
        fun(temp, s, root);
        return temp;
        
    }
}