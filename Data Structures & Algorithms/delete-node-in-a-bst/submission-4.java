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
    public TreeNode deleteNode(TreeNode root, int val) {
        if(root == null){
            return null;
        }


    
        if(val>root.val) {
            root.right = deleteNode(root.right, val);
        } else if (val<root.val){
            root.left = deleteNode(root.left, val);
        } else{
            if(root.left == null){
                return root.right;
            } else if(root.right == null){
                return root.left;
            }

            TreeNode minNode = minValueNode(root.right);
            root.val = minNode.val;
            root.right = deleteNode(root.right, minNode.val);
        }
        
        return root;
    }
    private TreeNode minValueNode(TreeNode node) {
        TreeNode current = node;
        while(current != null && current.left != null){
            current = current.left;
        }

        return current;
    }
}