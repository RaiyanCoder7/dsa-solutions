/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        left = right = null;
    }
} */

class Solution {
    int findCeil(Node root, int x) {
        int ceil = -1;
        Node curr = root;
        while(curr != null) {
            if(curr.data == x) {
                return curr.data;
            }
            if(curr.data > x) {
                ceil = curr.data;
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return ceil;
    }
}