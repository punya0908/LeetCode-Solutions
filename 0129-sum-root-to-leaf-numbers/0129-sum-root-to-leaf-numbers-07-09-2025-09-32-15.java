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
    int fun(TreeNode root, int num){
        int sum = 0;
        if(root == null){
            return sum;
        }
        num = num * 10 + root.val;
        if(root.left == null && root.right == null){
            sum += num;
            num = num/10;
            return sum;
        }
        return sum + fun(root.left, num) + fun(root.right, num);

    }
    public int sumNumbers(TreeNode root) {
        return fun(root, 0);
    }
}