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
    int index = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return buildTree(preorder , map , 0, preorder.length-1);
    }
    public TreeNode buildTree(int[] preorder, Map<Integer,Integer> map, int start, int end) {
        if(start>end) return null;
        int value=preorder[index++];
        TreeNode root = new TreeNode(value);
        int mid = map.get(value);
        root.left = buildTree(preorder,map,start,mid-1);
        root.right = buildTree(preorder,map,mid+1,end);
        return root;
    }
}
