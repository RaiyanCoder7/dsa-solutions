/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    public int minTime(Node root, int target) {
        if(root == null) {
            return 0;
        }
        Map<Node, Node> parentMap = new HashMap<>();
        Node targetNode = mapParentsAndFindTargetNode(root, target, parentMap);
        if(targetNode == null) {
            return 0;
        }
        Deque<Node> q = new ArrayDeque<>();
        Set<Node> visit = new HashSet<>();
        q.offer(targetNode);
        visit.add(targetNode);
        int sec = 0;
        while(!q.isEmpty()) {
            int size = q.size();
            boolean fireSpread = false;
            for(int i = 0; i < size; i++) {
                Node curr = q.poll();
                Node[] neighbors = {
                    curr.left,
                    curr.right,
                    parentMap.get(curr)
                };
                for(Node next : neighbors) {
                    if(next != null && visit.add(next)) {
                        q.offer(next);
                        fireSpread = true;
                    }
                }
            }
            if(fireSpread) {
                sec++;
            }
        }
        return sec;
    }
    
    private Node mapParentsAndFindTargetNode(Node root, int target, Map<Node, Node> parentMap) {
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        parentMap.put(root, null);
        Node found = null;
        while(!stack.isEmpty()) {
            Node curr = stack.pop();
            if(curr.data == target) {
                found = curr;
            }
            if(curr.right != null) {
                parentMap.put(curr.right, curr);
                stack.push(curr.right);
            }
            if(curr.left != null) {
                parentMap.put(curr.left, curr);
                stack.push(curr.left);
            }
        }
        return found;
    }
}