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
    int c=0;
    public int diameterOfBinaryTree(TreeNode root) {
        cost(root);
        return c;
    }
    public int cost(TreeNode root){
        if(root==null)return 0;
        
        int lh=cost(root.left);
        int rh=cost(root.right);
         c=Math.max(c,lh+rh);
        return 1+Math.max(lh,rh);
    }
}
