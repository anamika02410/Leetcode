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
    public int maxSumBST(TreeNode root) {
        return valid(root).ans;
    }
    public bstpair valid(TreeNode root){
        if(root==null){
            return new bstpair();
        }
        bstpair leftbstp=valid(root.left);
        bstpair rightbstp=valid(root.right);
        bstpair selfbstp=new bstpair();
        selfbstp.min=Math.min(root.val,Math.min(leftbstp.min,rightbstp.min));
        selfbstp.max=Math.max(root.val,Math.max(leftbstp.max,rightbstp.max));
        selfbstp.isbst=leftbstp.isbst && rightbstp.isbst && root.val>leftbstp.max && root.val<rightbstp.min;
        if(selfbstp.isbst){
            selfbstp.ans=Math.max(leftbstp.sum+rightbstp.sum+root.val,Math.max(leftbstp.ans,rightbstp.ans));
            selfbstp.sum=leftbstp.sum+rightbstp.sum+root.val;
        }
        else{
            selfbstp.ans=Math.max(leftbstp.ans,rightbstp.ans);
        }
        return selfbstp;

    }
    class bstpair{
        boolean isbst=true;
        long min=Long.MAX_VALUE;
        long max=Long.MIN_VALUE;
        int sum=0;
        int ans=0;
    }
}