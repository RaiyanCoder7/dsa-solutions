/* Node Structure
class Node{
    int data;
    Node left, right;
    Node(int key)
    {
        data = key;
        left = right = null;
    }
}
*/

class Solution {
    public boolean isSumProperty(Node root) {
        if(root == null) {
            return true;
        }
        Deque<Node> q = new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()) {
            Node curr = q.poll();
            if(curr.left == null && curr.right == null) {
                continue;
            }
            long leftVal = (curr.left != null) ? curr.left.data : 0L;
            long rightVal = (curr.right != null) ? curr.right.data : 0L;
            if(curr.data != leftVal + rightVal) {
                return false;
            }
            if(curr.left != null) {
                q.offer(curr.left);
            }
            if(curr.right != null) {
                q.offer(curr.right);
            }
        }
        return true;
    }
}