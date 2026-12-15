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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return solve(root,targetSum);
    }
    public boolean solve(TreeNode root,int targetsum){
        int sum=0;
        if(root==null){
            return false;
        }
        if(root.left==null && root.right==null){
            return targetsum==root.val;
        }
        targetsum=targetsum-root.val;
        
        boolean left=solve(root.left,targetsum);
        boolean right=solve(root.right,targetsum);
        return left||right;

    }
}