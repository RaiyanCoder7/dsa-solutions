/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    private boolean isLeaf(Node node) {
        return node != null && node.left == null && node.right == null;
    }
    
    private void addLeftBoundary(Node node, ArrayList<Integer> ans) {
        Node curr = node.left;
        while(curr != null) {
            if(!isLeaf(curr)) {
                ans.add(curr.data);
            }
            curr = (curr.left != null) ? curr.left : curr.right;
        }
    }
    
    private void addLeaves(Node node, ArrayList<Integer> ans) {
        if(node == null) {
            return;
        }
        if(isLeaf(node)) {
            ans.add(node.data);
            return;
        }
        addLeaves(node.left, ans);
        addLeaves(node.right, ans);
    }
    
    private void addReverseRightBoundary(Node node, ArrayList<Integer> ans) {
        Deque<Integer> temp = new ArrayDeque<>();
        Node curr = node.right;
        while(curr != null) {
            if(!isLeaf(curr)) {
                temp.push(curr.data);
            }
            curr = (curr.right != null) ? curr.right : curr.left;
        }
        while(!temp.isEmpty()) {
            ans.add(temp.pop());
        }
    }
    
    public ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) {
            return ans;
        }
        if(!isLeaf(root)) {
            ans.add(root.data);
        }
        addLeftBoundary(root, ans);
        addLeaves(root, ans);
        addReverseRightBoundary(root, ans);
        return ans;
    }
}