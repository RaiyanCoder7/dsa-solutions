/* Structure of binary tree node
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left = right = null;
    }
}*/
class Solution {
    public ArrayList<Integer> diagonal(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) {
            return ans;
        }
        Deque<Node> q = new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()) {
            Node curr = q.poll();
            while(curr != null) {
                ans.add(curr.data);
                if(curr.left != null) {
                    q.offer(curr.left);
                }
                curr = curr.right;
            }
        }
        return ans;
    }
}