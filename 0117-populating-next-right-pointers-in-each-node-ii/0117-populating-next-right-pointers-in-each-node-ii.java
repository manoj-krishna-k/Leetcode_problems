/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root==null)return null;
        Deque<Node>q=new ArrayDeque<>();
        q.offer(root);
        root.next=null;
        while(!q.isEmpty()){
            int siz=q.size();
            ArrayList<Node>list=new ArrayList<>();

            for(int i=0;i<siz;i++){
                Node temp=q.poll();
                if(temp.left!=null){
                    list.add(temp.left);
                    q.add(temp.left);
                }
                if(temp.right!=null){
                    list.add(temp.right);
                    q.add(temp.right);
                }
                

            }if(list.isEmpty())continue;
            Node curr=list.get(0);
            curr.next=null;
            for(int i=1;i<list.size();i++){
                curr.next=list.get(i);
                curr=curr.next;
                //System.out.print(list.get(i).val+" ");
            }
            curr.next=null;

        }
        return root;
    }
}