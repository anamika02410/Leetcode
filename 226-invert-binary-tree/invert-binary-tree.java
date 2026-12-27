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
    public TreeNode invertTree(TreeNode root) {
        return solve( root);
    }
    public TreeNode solve(TreeNode root){
        if(root==null){
            return null;
        }
    Queue<TreeNode> q=new LinkedList<>();
    q.add(root);
    while(!q.isEmpty()){
        int size=q.size();
        for(int i=0;i<size;i++){
            TreeNode remove=q.poll();
            TreeNode temp=remove.left;
            remove.left=remove.right;
            remove.right=temp;
            if(remove.right!=null){
                q.add(remove.right);
            }
            if(remove.left!=null){
                q.add(remove.left);
            }
        }
    } 
        return root;

    }
}