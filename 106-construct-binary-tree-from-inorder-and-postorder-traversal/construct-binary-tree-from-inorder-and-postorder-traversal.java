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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        return create(postorder,inorder,0,inorder.length-1,0,postorder.length-1);
    }
    public TreeNode create(int[]post,int[]in,int inlo,int inhi,int postlo,int posthi){
        if(postlo>posthi || inlo>inhi){
            return null;
        }
        TreeNode node=new TreeNode(post[posthi]);
        int idx=search(in,inlo,inhi,post[posthi]);
        int nel=idx-inlo;
        node.left=create(post,in,inlo,idx-1,postlo,postlo+nel-1);
        node.right=create(post,in,idx+1,inhi,postlo+nel,posthi-1);
        return node;
    }
    public int search(int[]in,int si,int ei,int item){
        for(int i=si;i<=ei;i++){
            if(in[i]==item){
                return i;
            }
        }
        return -1;
    }
}