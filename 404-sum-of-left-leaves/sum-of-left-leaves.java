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
    public int sumOfLeftLeaves(TreeNode root) {
        return sum(root,0);
    }
    public int sum(TreeNode root,int s){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return s;  
        }
        int left=sum(root.left,0);
        int right=sum(root.right,0);
      if(root.left!=null && root.left.left==null && root.left.right==null){
        s=s+root.left.val;
      }
      return s+left+right;
    }
}