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
    public int maxDepth(TreeNode root) {
       return maxdepth(root);
    }
    public int maxdepth(TreeNode root){
        if(root==null)return 0;
        int c=0;
        int hr=maxdepth(root.left);
        int hl=maxdepth(root.right);
        c=Math.max(hr,hl);
        return c+1;
    }
}
