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
    public int maxLevelSum(TreeNode root) {
        int lev=1;
        if(root==null)return 0;
        Deque<TreeNode>q=new ArrayDeque<>();
        q.offer(root);
        int ans=Integer.MIN_VALUE;
        int res=1;
        while(!q.isEmpty()){
            int siz=q.size();
            int sum=0;
            for(int i=0;i<siz;i++){
                TreeNode node=q.pollFirst();
                sum+=node.val;
                if(node.left!=null)q.add(node.left);
                if(node.right!=null)q.add(node.right);

            }
            if(sum>ans){
                ans=sum;
                res=lev;
            }
            lev++;
            
        }
        return res;
    }
}