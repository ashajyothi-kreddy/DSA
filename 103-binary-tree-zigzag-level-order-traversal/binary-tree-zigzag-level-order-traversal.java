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
        if(root == null) return ans;
        Queue<TreeNode> q=new LinkedList<TreeNode>();
        q.add(root);
        int f=0;
        while(!q.isEmpty()){
            int l=q.size();
            List<Integer> ls=new ArrayList<Integer>();
            for(int i=0;i<l;i++){
                TreeNode node=q.poll();
                ls.add(node.val);
                if(node.left!=null){
                    q.offer(node.left);
                }
                if(node.right!=null){
                    q.offer(node.right);
                }
            }
            if(f==1){
                Collections.reverse(ls);
            }
             ans.add(ls);
            if(f==0){
                f=1;
            }
            else if(f==1){
                f=0;
            }
        }
       
        return ans;
    }
}