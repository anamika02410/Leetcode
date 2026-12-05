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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
            List<Integer>list=new ArrayList<>();
            for(int i=0;i<size;i++){
        TreeNode remove=q.poll();
         list.add(remove.val);
        if(remove.left!=null){
            q.add(remove.left);
        }
        if(remove.right!=null){
            q.add(remove.right);
        }
    }
    ans.add(0,list);
        }
    return ans; 
    }
}