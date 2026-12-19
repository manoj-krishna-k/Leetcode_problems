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
    public List<Integer> rightSideView(TreeNode root) {
        if(root==null)return new ArrayList<Integer>();
        Deque<TreeNode>q=new ArrayDeque<>();
        q.offer(root);
        List<Integer>list=new ArrayList<>();
        list.add(root.val);
        while(!q.isEmpty()){
            int siz=q.size();
            for(int i=0;i<siz;i++){
                TreeNode node=q.poll();
                if(node.left!=null)q.offer(node.left);
                if(node.right!=null)q.offer(node.right);
            }
            if(siz>0 && q.peekLast()!=null)list.add(q.peekLast().val);
        }
        return list;
    }
}