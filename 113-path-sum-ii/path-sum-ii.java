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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans =new ArrayList<>();
        List<Integer> ll=new ArrayList<>();
        return solve(root,targetSum,ans,ll,0);
    }
    public List<List<Integer>> solve(TreeNode root,int targetSum,List<List<Integer>> ans,List<Integer>ll,int sum){
        if(root==null){
            return ans;
        }
        
   ll.add(root.val);
   sum+=root.val;
           
     if(root.left==null && root.right==null){
        if(targetSum==sum){
        ans.add(new ArrayList<>(ll));
        }
     }
        solve(root.left,targetSum,ans,ll,sum);
        solve (root.right,targetSum,ans,ll,sum);
        ll.remove(ll.size()-1);
        return ans;

    }
}