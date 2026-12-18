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
    public List<Integer> inorderTraversal(TreeNode root) {
     List<Integer> ans=new ArrayList<>();
     inorder(root,ans);
     return ans;
    }
    
    private void inorder(TreeNode nn,List<Integer> ans)
{
        if(nn==null){
            return;
        }
        inorder(nn.left,ans);
        ans.add(nn.val);
        inorder(nn.right,ans);
    }
}