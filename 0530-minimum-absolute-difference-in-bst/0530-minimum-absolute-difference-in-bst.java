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
    public int getMinimumDifference(TreeNode root) {
        if(root==null)return 0;
        Queue<TreeNode> q=new ArrayDeque<>();
        ArrayList<Integer>list=new ArrayList<>();
        list.add(root.val);
        int diff=Integer.MAX_VALUE;
        q.offer(root);
        while(!q.isEmpty()){
            int size=q.size();
            
            for(int i=0;i<size;i++){
                TreeNode temp=q.poll();
                if(temp.left!=null){
                    q.offer(temp.left);
                    for(int k=0;k<list.size();k++)diff=Math.min(diff,Math.abs(temp.left.val-list.get(k)));
                    list.add(temp.left.val);
                }
                if(temp.right!=null){
                    q.offer(temp.right);
                    for(int k=0;k<list.size();k++)diff=Math.min(diff,Math.abs(list.get(k)-temp.right.val));
                    list.add(temp.right.val);
                }
            }
        }
        return diff;
    }
}