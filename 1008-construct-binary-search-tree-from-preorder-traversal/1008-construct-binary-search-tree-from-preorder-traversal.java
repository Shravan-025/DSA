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
    public TreeNode buildTree(TreeNode root,int key){
        if(key<root.val){
            if(root.left!=null) buildTree(root.left,key);
            else{
                root.left = new TreeNode(key);
            }
        }
        else{
            if(root.right!=null) buildTree(root.right,key);
            else{
                root.right = new TreeNode(key);
            }
        }
        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root = new TreeNode(preorder[0]);

        for(int i=1; i<preorder.length; i++){
            root = buildTree(root,preorder[i]);
        }

        return root;
    }
}