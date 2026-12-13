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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return root;
        
        else if(root.val < key){
            root.right = deleteNode(root.right,key);
        }

        else if(root.val>key){
            root.left = deleteNode(root.left,key);
        }

        else{
            if(root.right == null) return root.left;
            if(root.left == null) return root.right;

            TreeNode succesor = root.right;

            while(succesor.left != null){
                succesor = succesor.left;
            }

            root.val = succesor.val;
            root.right = deleteNode(root.right,succesor.val);

            return root;
        }
        return root;
    }
}