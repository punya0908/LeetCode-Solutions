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
    void fun(int s, TreeNode root, int targetSum, List<List<Integer>> res, List<Integer> temp){
        if(root == null) return;
        s = root.val + s;
        temp.add(root.val);
        if(root.left == null && root.right == null){
            if(s == targetSum) res.add(new ArrayList<>(temp));
        }
        fun(s, root.left, targetSum, res, temp);
        fun(s, root.right, targetSum, res, temp);
        temp.remove(temp.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        // int s = 0;
        fun(0, root, targetSum, res, temp);
        return res;
    }
}