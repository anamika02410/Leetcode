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
    public boolean isBalanced(TreeNode root) {
         return  balanced(root).isBal;
    }
    public balancepair balanced(TreeNode root){
    if(root==null){
        return new balancepair();
    }
        balancepair lbp=balanced(root.left);
        balancepair rbp=balanced(root.right);
        balancepair sbp=new balancepair();
        sbp.ht=Math.max(lbp.ht,rbp.ht)+1;
        boolean sb=Math.abs(lbp.ht-rbp.ht)<=1;
        sbp.isBal=lbp.isBal && rbp.isBal && sb;
        return sbp;
    }
    class balancepair{
        boolean isBal=true;
        int ht=-1;
    }


}