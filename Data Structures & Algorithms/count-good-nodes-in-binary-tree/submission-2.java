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
    int count =0;
    public int goodNodes(TreeNode root) {
        goodNodes(root,root.val,Integer.MIN_VALUE);
        return count;
    }
    public int goodNodes(TreeNode root ,int value , int max){
        if(root==null) return 0;
        if(root.val>=max){
            count++;
            max= root.val;
        }
        int left = goodNodes(root.left,value,max);
        int right = goodNodes(root.right,value,max);
        return 0;
    }
}
