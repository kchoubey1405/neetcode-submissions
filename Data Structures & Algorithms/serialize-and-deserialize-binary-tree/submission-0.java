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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root==null) return "";
        Queue<TreeNode> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node!=null){
                sb.append(node.val).append(",");
                q.offer(node.left);
                q.offer(node.right);
            }else{
                sb.append("#").append(",");
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data.isEmpty()) return null;
        String[] str = data.split(",");
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(Integer.parseInt(str[0]));
        q.offer(root);
        int index = 1;
        while(!q.isEmpty() && index<str.length){
            TreeNode node = q.poll();
            String s = str[index++];
            if(!s.isEmpty()){
                if(s.equals("#")){
                    node.left = null;
                }else{
                    node.left = new TreeNode(Integer.parseInt(s));
                    q.offer(node.left);
                }  
            }
            s = str[index++];
            if(!s.isEmpty()){
                if(s.equals("#")){
                    node.right = null;
                }else{
                    node.right = new TreeNode(Integer.parseInt(s));
                    q.offer(node.right);
                }  
            }
        }
        return root;
    }
}
