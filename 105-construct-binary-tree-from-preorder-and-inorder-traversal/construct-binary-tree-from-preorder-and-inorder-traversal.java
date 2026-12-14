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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return create(preorder,inorder,0,inorder.length-1,0,preorder.length-1);
    }
    public TreeNode create(int[]pre,int[]in,int inlow,int inhi,int plow,int phi){
        if(inlow>inhi || plow>phi){
            return null;
        }
        TreeNode node=new TreeNode(pre[plow]);
         int idx=search(in,inlow,inhi,pre[plow]);
         int nel=idx-inlow;
         node.left=create(pre,in,inlow,idx-1,plow+1,plow+nel);
         node.right=create(pre,in,idx+1,inhi,plow+nel+1,phi);
         return node;
    }
    public int search(int[]in,int si,int ei,int item){
        for(int i=si;i<=ei;i++){
            if(in[i]==item){
                return i;
            }
        }
        return 0;
    }
}