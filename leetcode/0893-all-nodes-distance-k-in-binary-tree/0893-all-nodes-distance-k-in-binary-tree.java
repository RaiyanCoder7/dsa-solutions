/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> res = new ArrayList<>();
        if(root == null) {
            return res;
        }
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        populateParents(root, null, parentMap);
        Deque<TreeNode> q = new ArrayDeque<>();
        Set<TreeNode> visit = new HashSet<>();
        q.offer(target);
        visit.add(target);
        int distance = 0;
        while(!q.isEmpty()) {
            int size = q.size();
            if(distance == k) {
                for(TreeNode node : q) {
                    res.add(node.val);
                }
                return res;
            }
            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                TreeNode[] neighbors = {
                    curr.left,
                    curr.right,
                    parentMap.get(curr)
                };
                for(TreeNode next : neighbors) {
                    if(next != null && visit.add(next)) {
                        q.offer(next);
                    }
                }
            }
            distance++;
        }
        return res;
    }
    
    private void populateParents(TreeNode node, TreeNode parent, Map<TreeNode, TreeNode> parentMap) {
        if(node == null) {
            return;
        }
        parentMap.put(node, parent);
        populateParents(node.left, node, parentMap);
        populateParents(node.right, node, parentMap);
    }
}