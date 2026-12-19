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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        return solve(root,ans);
    }
    public List<List<Integer>> solve(TreeNode root,List<List<Integer>>ans){
        if(root==null){
            return ans;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        boolean leftToright=true;
        while(!q.isEmpty()){
            int size=q.size();
            LinkedList<Integer> ll=new LinkedList<>();
            for(int i=0;i<size;i++){
                TreeNode remove=q.poll();
                if(leftToright){
                ll.addLast(remove.val);
                }
                else{
                    ll.addFirst(remove.val);
                }
                if(remove.left!=null){
                    q.add(remove.left);
                }
                if(remove.right!=null){
                    q.add(remove.right);
                }
            }
             ans.add(ll);
             leftToright=!leftToright;
        }
       
        return ans;
    }
}