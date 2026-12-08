/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}
*/

class Solution {
    private static class Pair {
        final Node node;
        final int hd;
        Pair(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }
    public ArrayList<Integer> bottomView(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) {
            return ans;
        }
        Map<Integer, Integer> map = new TreeMap<>();
        Deque<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(root, 0));
        while(!q.isEmpty()) {
            Pair current = q.poll();
            Node curr = current.node;
            int hd = current.hd;
            map.put(hd, curr.data);
            if(curr.left != null) {
                q.offer(new Pair(curr.left, hd - 1));
            }
            if(curr.right != null) {
                q.offer(new Pair(curr.right, hd + 1));
            }
        }
        ans.addAll(map.values());
        return ans;
        
    }
}