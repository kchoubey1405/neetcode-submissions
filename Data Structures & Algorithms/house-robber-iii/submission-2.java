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
    public int rob(TreeNode root) {
        int[] options = solve(root);
        return Math.max(options[0],options[1]);
    }
    public int[] solve(TreeNode root) {
        if(root==null) return new int[2];
        int[] leftChoice = solve(root.left);
        int[] rightChoice = solve(root.right);
        int options[] = new int[2];
        options[0] = root.val + leftChoice[1]+rightChoice[1];
        options[1] = Math.max(leftChoice[0],leftChoice[1]) + Math.max(rightChoice[0],rightChoice[1]);
        return options;
    }
}