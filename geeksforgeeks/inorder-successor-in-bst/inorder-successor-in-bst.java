/* Structure of a Binary Search Tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    public int inOrderSuccessor(Node root, Node k) {
        int successor = -1;
        Node curr = root;
        while(curr != null) {
            if(curr.data > k.data) {
                successor = curr.data;
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return successor;
    }
}