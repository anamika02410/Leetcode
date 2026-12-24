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
    public List<Integer> postorderTraversal(TreeNode root) {
       List<Integer>ans=new  ArrayList<>();
      return postorder(root,ans);
    }
    private List<Integer> postorder(TreeNode nn,List<Integer>ans){
        if(nn==null){
            return ans;
        }
        postorder(nn.left,ans);
        postorder(nn.right,ans);
        ans.add(nn.val);
        return ans;
    }
}