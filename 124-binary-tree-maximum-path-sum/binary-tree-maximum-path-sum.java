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
    public int maxPathSum(TreeNode root) {
        return solve(root);
    }
    public int solve(TreeNode root){
        if(root==null){
            return Integer.MIN_VALUE;
        }
        int left=solve(root.left);
        int right=solve(root.right);
        int self=Math.max(0,s(root.left))+Math.max(0,s(root.right))+root.val;
        return Math.max(self,Math.max(left,right));
    }
    public int s(TreeNode root){
        if(root==null){
            return 0;
        }
        int ls=s(root.left);
        int rs=s(root.right);
        return Math.max(0,Math.max(ls,rs))+root.val;
    }
}