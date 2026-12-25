/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;

    public Node(int val)
    {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public ArrayList<Integer> merge(Node r1, Node r2) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        inorder(r1, list1);
        inorder(r2, list2);
        ArrayList<Integer> merged = new ArrayList<>(list1.size() + list2.size());
        int i = 0;
        int j = 0;
        while(i < list1.size() && j < list2.size()) {
            if(list1.get(i) <= list2.get(j)) {
                merged.add(list1.get(i++));
            } else {
                merged.add(list2.get(j++));
            }
        }
        while(i < list1.size()) {
            merged.add(list1.get(i++));
        }
        while(j < list2.size()) {
            merged.add(list2.get(j++));
        }
        return merged;
    }
    
    private void inorder(Node root, ArrayList<Integer> out) {
        Deque<Node> stack = new ArrayDeque<>();
        Node curr = root;
        while(curr != null || !stack.isEmpty()) {
            while(curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            out.add(curr.data);
            curr = curr.right;
        }
    }
}